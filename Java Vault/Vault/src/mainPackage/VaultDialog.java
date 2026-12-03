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

import java.io.IOException;

import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.jface.dialogs.DialogSettings;
import org.eclipse.jface.dialogs.IDialogSettings;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.widgets.*;

public class VaultDialog extends Dialog {
	private final static String PADDING = "    ";

	private final static String DIALOG_X_ORIGIN = "DIALOG_X_ORIGIN";
	private final static String DIALOG_Y_ORIGIN = "DIALOG_Y_ORIGIN";

	private DialogSettings dialogSettings;

    private Point initialSize, initialLocation;

	protected DialogSettings getDialogSettings() {
		return dialogSettings;
	}

	protected boolean allowOnLineHelp() {
		return true;
	}

	protected String getSettingsFileName()
	{
		return String.format("%s.txt", getClass().getSimpleName());
	}
	
	private String getSettingsFilePath() {
		return String.format(
                "%s%s%s",
                FileUtils.getConfigRootPath(),
                PortabilityUtils.getFileSeparator(),
                getSettingsFileName());
	}

	/**
	 * Load fields with content after the minimum dialog box size calculation has been performed. If there are fields
     * with content that should be considered for the minimum size calculation, load those fields in createDialogArea.
	 */
	protected void populateFields() {
	}

	protected String getHelpPageName() {
		// Ensure that the proper on-line help topic is displayed when the user clicks F1. Note: Linux users may need
		// to use Ctrl+F1.
		return String.format("Dialogs_%s", this.getClass().getSimpleName());
	}

	@Override
	protected Control createDialogArea(Composite parent) {
		final Control result = super.createDialogArea(parent);

		// Help listener doesn't work, at least on Linux
		// parent.addHelpListener(e -> HelpUtils.ProcessHelpRequest(getHelpPageName()));

		return result;
	}

    protected IDialogSettings getDialogBoundsSettings(){
        return dialogSettings;
    }

    protected int getDialogBoundsStrategy(){
        return DIALOG_PERSISTLOCATION | DIALOG_PERSISTSIZE;
    }
	
    @Override
	public boolean close() {
		final Shell shell = getShell();

		if (shell != null) {
			final var dialogScreenLocation = shell.getLocation();

			final boolean result = super.close();

			final String settingsFilePath = getSettingsFilePath();

			try {
				Globals.getLogger().info(String.format("VaultDialog.close: saving DialogSettings to %s", settingsFilePath));

				// Save dialog screen location, not coordinates relative to parent shell!
				dialogSettings.put(DIALOG_X_ORIGIN, dialogScreenLocation.x);
				dialogSettings.put(DIALOG_Y_ORIGIN, dialogScreenLocation.y);

				dialogSettings.save(settingsFilePath);

				logFileContents();
			} catch (IOException e) {
				Globals.getLogger().info(
						String.format(
								"VaultDialog.close: error saving settings to \"%s\": %s",
								settingsFilePath,
								e.getMessage()));
			}

			return result;
		}
		else {
			Globals.getLogger().info("VaultDialog.close: null getShell() result");

			return true;
		}
	}

	protected VaultDialog(Shell parentShell) {
		super(parentShell);

		int shellStyle = SWT.CLOSE | SWT.TITLE | SWT.APPLICATION_MODAL;

		if (isResizable()) {
			shellStyle |= (SWT.RESIZE | SWT.MAX);
		}

		setShellStyle(shellStyle);
	}

    @Override
    protected Point getInitialSize() {
        final var value = initialSize != null ? initialSize : super.getInitialSize();

        Globals.getLogger().info(String.format("VaultDialog.getInitialSize: %s", value));

        return value;
    }

    @Override
    protected Point getInitialLocation(Point initialSize) {
        final var value = initialLocation != null ? initialLocation : super.getInitialLocation(getInitialSize());

        Globals.getLogger().info(String.format("VaultDialog.getInitialLocation: %s", value));

        return value;
    }

	@Override
	public int open() {
		dialogSettings = new DialogSettings("settings");

        final String settingsFilePath = getSettingsFilePath();

		try {
            Globals.getLogger().info(
                    String.format("VaultDialog.open: loading DialogSettings from %s", settingsFilePath));

            logFileContents();

			dialogSettings.load(settingsFilePath);

            var dialogXOrigin = dialogSettings.getInt(DIALOG_X_ORIGIN);
            var dialogYOrigin = dialogSettings.getInt(DIALOG_Y_ORIGIN);
            var dialogWidth = dialogSettings.getInt("DIALOG_WIDTH");
            var dialogHeight = dialogSettings.getInt("DIALOG_HEIGHT");

            initialLocation = new Point(dialogXOrigin, dialogYOrigin);
            initialSize = new Point(dialogWidth, dialogHeight);

            Globals.getLogger().info(String.format("VaultDialog.open: set initialLocation to %s", initialLocation));
            Globals.getLogger().info(String.format("VaultDialog.open: set initialSize to %s", initialSize));
		} catch (IOException e) {
            Globals.getLogger().info(String.format("VaultDialog.open: error saving settings to \"%s\": %s",
                    settingsFilePath, e.getMessage()));
		}
		
		return super.open();
	}

	@Override
	protected void configureShell(Shell newShell) {
		super.configureShell(newShell);
		
		final Image icon = Globals.getImageRegistry().get(Globals.IMAGE_REGISTRY_VAULT_ICON);
		newShell.setImage(icon);

		final Display display = Display.getCurrent();

		// For some reason, help listener doesn't work, at least on Linux.
		final Listener keyFilter = event -> {
			// Only intercept if this specific dialog is the active window
			if (newShell != null && !newShell.isDisposed() && newShell.getDisplay().getActiveShell() == newShell) {

				if (event.keyCode == SWT.F1) {
					HelpUtils.ProcessHelpRequest(getShell(), getHelpPageName());

					event.doit = false; // Prevents the dialog from closing
				}
			}
		};

		if (allowOnLineHelp()) {
			newShell.getDisplay().addFilter(SWT.KeyDown, keyFilter);
		}

        // Crucial: Clean up the global filter when the dialog closes
		newShell.addDisposeListener(e ->
		{
			if (allowOnLineHelp()) {
				display.removeFilter(SWT.KeyDown, keyFilter);
			}
		});

		final Listener helpFilter = event -> {
			// Check if the event originated inside your dialog
			if (event.widget instanceof Control && ((Control) event.widget).getShell() == newShell) {
				HelpUtils.ProcessHelpRequest(getHelpPageName());
			}
		};

		if (allowOnLineHelp()) {
			display.addFilter(SWT.Help, helpFilter);
		}

		// Remember to remove the filter when the dialog closes!
		newShell.addDisposeListener(e ->
		{
			if (allowOnLineHelp())
			{
				display.removeFilter(SWT.Help, helpFilter);
			}
		});
	}

	@Override
	public void create() {
		super.create();

		final Point minimumSize = getShell().computeSize(SWT.DEFAULT, SWT.DEFAULT);
		getShell().setMinimumSize(minimumSize);
		
		populateFields();
	}

	public Label createStatusLabel(Composite parent) {
		final Label statusLabel = new Label(parent, SWT.NONE);

		statusLabel.setLayoutData(new GridData(GridData.HORIZONTAL_ALIGN_FILL));

		return statusLabel;
	}

	public void setStatusLabelText(Label statusLabel, String text) {
		statusLabel.setText(String.format("%s%s%s", PADDING, text, PADDING));
	}

    private void logFileContents() {
        try {
            Globals.getLogger().info(String.format("File contents:\n%s", FileUtils.readFile(getSettingsFilePath())));
        } catch(Exception ex) {
            Globals.getLogger().info(String.format("Cannot read file: %s", ex.getMessage()));
        }
    }
}