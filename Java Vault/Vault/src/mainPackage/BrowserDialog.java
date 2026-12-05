/*
  Vault 3
  (C) Copyright 2026, Eric Bergman-Terrell
  
  This file is part of Vault 3.

  Vault 3 is free software: you can redistribute it and/or modify
  it under the terms of the GNU General Public License as published by
  the Free Software Foundation, either version 3 of the License, or
  (at your option) any later version.

  Vault 3 is distributed in the hope that it will be useful,
  but WITHOUT ANY WARRANTY; without even the implied warranty of
  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
  GNU General Public License for more details.

  You should have received a copy of the GNU General Public License
  along with Vault 3.  If not, see <http://www.gnu.org/licenses/>.
*/

package mainPackage;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.swt.SWT;
import org.eclipse.swt.browser.*;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.graphics.Font;
import org.eclipse.swt.graphics.FontData;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.program.Program;
import org.eclipse.swt.widgets.*;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;

public class BrowserDialog extends VaultDialog {
	private final String url;

	private Browser browser;

	private TitleListener titleListener;

	private LocationListener locationListener;

	@Override
	protected boolean isResizable() {
		return true;
	}

	protected BrowserDialog(Shell parentShell, String url) {
		super(parentShell);

		this.url = url;

		setShellStyle(SWT.CLOSE | SWT.MODELESS | SWT.BORDER | SWT.TITLE | SWT.RESIZE | SWT.MAX | SWT.MIN);
		setBlockOnOpen(false);
	}

	@Override
	protected boolean allowOnLineHelp() {
		return false;
	}

	private Font getButtonFont(Control button) {
		final Display display = button.getDisplay();
		final Font currentFont = button.getFont();
		FontData[] fontData = currentFont.getFontData();

		// Update the height (point size) for all FontData elements
        for (FontData fontDatum : fontData) {
            fontDatum.setHeight(fontDatum.getHeight() * 2);
        }

		return new Font(display, fontData);
	}

	@Override
	protected Control createDialogArea(Composite parent) {
		final Composite composite = (Composite) super.createDialogArea(parent);
		composite.setLayout(new GridLayout(1, false));

		GridLayout gridLayout = new GridLayout(4, true);
		gridLayout.marginWidth = 0;
		gridLayout.marginHeight = 0;
		final Composite buttonsComposite = new Composite(composite, SWT.NONE);
		buttonsComposite.setLayout(gridLayout);
		GridData gridData = new GridData(SWT.FILL);
		gridData.grabExcessHorizontalSpace = true;
		gridData.horizontalAlignment = SWT.FILL;
		buttonsComposite.setLayoutData(gridData);

		final Button backButton = new Button(buttonsComposite, SWT.PUSH);
		Font buttonFont = getButtonFont(backButton);
		backButton.setFont(buttonFont);
		backButton.setText("←");
		backButton.setToolTipText("Back");

		final Button forwardButton = new Button(buttonsComposite, SWT.PUSH);
		forwardButton.setFont(buttonFont);
		forwardButton.setText("→");
		forwardButton.setToolTipText("Forward");

		final Button homeButton = new Button(buttonsComposite, SWT.PUSH);
		homeButton.setFont(buttonFont);
		homeButton.setText("⌂");
		homeButton.setToolTipText("Home");

		final Button refreshButton = new Button(buttonsComposite, SWT.PUSH);
		refreshButton.setFont(buttonFont);
		refreshButton.setText("⟳");
		refreshButton.setToolTipText("Refresh");

		gridData = new GridData();
		gridData.grabExcessHorizontalSpace = true;
		gridData.horizontalAlignment = SWT.FILL;
		gridData.grabExcessVerticalSpace = true;
		gridData.verticalAlignment = SWT.FILL;
		composite.setLayoutData(gridData);

		browser = new Browser(composite, SWT.NONE);
		browser.setLayoutData(gridData);

		titleListener = event -> getShell().setText(event.title);

		locationListener = new LocationListener() {
			@Override
			public void changing(LocationEvent event) {
				if (event.location.startsWith("https://") || event.location.startsWith("mailto:")) {
					Program.launch(event.location);

					// Don't want to display a blank page in the original browser window.
					event.doit = false;
				}
			}

			@Override
			public void changed(LocationEvent event) {
			}
		};

		browser.addTitleListener(titleListener);
		browser.addLocationListener(locationListener);

		browser.setUrl(url);

		backButton.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				browser.back();
			}

			@Override
			public void widgetDefaultSelected(SelectionEvent e) {
			}
		});

		forwardButton.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				browser.forward();
			}

			@Override
			public void widgetDefaultSelected(SelectionEvent e) {
			}
		});

		homeButton.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				browser.setUrl(url);
			}

			@Override
			public void widgetDefaultSelected(SelectionEvent e) {
			}
		});

		refreshButton.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				browser.refresh();
			}

			@Override
			public void widgetDefaultSelected(SelectionEvent e) {
			}
		});

		composite.pack();
		
		return composite;
	}

	@Override
	protected void buttonPressed(int buttonId) {
		if (buttonId == IDialogConstants.CLOSE_ID) {
			close();
		}
		else {
			super.buttonPressed(buttonId);
		}
	}

	@Override
	protected void createButtonsForButtonBar(Composite parent) {
		createButton(parent, IDialogConstants.CLOSE_ID, IDialogConstants.CLOSE_LABEL, true);
	}

	@Override
	public boolean close() {
		browser.removeTitleListener(titleListener);
		browser.removeLocationListener(locationListener);

		Globals.setBrowserDialog(null);

		return super.close();
	}
}