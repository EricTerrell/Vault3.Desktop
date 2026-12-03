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

import java.text.MessageFormat;

/**
 * @author Eric Bergman-Terrell
 *
 * Version History:
 * 
 * Software Version Document Version Notes
 * 0.00 - 0.38      1.0
 * 0.38 - 0.41		1.1
 * 0.42             1.2
 * 0.43             1.2				 Made saved searches document-specific, and encrypted (when the corresponding document is encrypted)
 * 0.44             1.2				 Performance improvements to document loading (no longer get NullPointerExceptions on null font strings). 
 *                                   Bug Fix: busy cursor is now displayed during document load process.
 * 0.45             1.2              Bug Fix: On Mac, printing always printed from the current position to the end of the document
 * 0.46				1.2				 Bug Fix: In some cases when documents are opened, the first outline item is not automatically selected.
 * 									 Bug Fix: When the first outline item is automatically selected after opening a document, text is not
 * 									 rendered in the item's font.
 * 									 When importing from the file system, folders and files are now sorted alphabetically.
 * 									 Bug Fix: Some keyboard accelerators were broken on Windows and Linux.
 * 0.47				1.2				 Added pdf file export.
 * 0.48				1.2				 Photo export is now multithreaded.
 * 									 Bug Fix: when user exports photos, and specifies a target folder that does not exist, and specifies that the
 * 									 folder should be deleted, a null pointer exception is no longer thrown.
 * 0.49				1.2				 Photos can now be specified by URL rather than just filename.
 * 0.50				1.2				 Vault 3 works better with file sync programs.
 * 0.51				1.2				 SMTP port can now be specified in email settings.
 * 0.52				1.2				 SSL can now be specified for SMTP email authentication.
 * 0.53				1.2				 Fixed case-insensitive searches in Russian and other languages.
 * 0.54 - 0.55		1.2				 Users can now specify the text background.
 * 0.56				1.2				 Rebuilt with latest Eclipse libraries.
 * 0.57				1.2				 Rebuilt with latest Eclipse libraries.
 * 0.58				1.2				 Unsuccessful attempt at bug fix: Settings sometimes discarded?
 * 0.59				1.2				 Bug Fix: Settings sometimes discarded
 * 0.60             1.2              Project can now be built with IDEA, in addition to Eclipse.
 * 0.61             1.2              Bug Fixes for OSX: 
 * 										1) Application name displays in menu rather than "SWT"
 * 										2) Application menu is available when the program starts.
 * 										3) Application does not interfere with system shutdown
 * 									 Using latest Eclipse libraries.
 * 0.62				1.2				 Bug Fix: when user clicks Ctrl+O and cancels the file open, document is no longer
 *                                   re-loaded.
 * 0.63				1.2				 Added the ability to automatically delete the current outline item when a photo file is deleted.
 * 0.64				1.2				 Bug Fix: in previous versions, when exporting photos to a device, the height or width of the exported images
 * 									 sometimes exceeded the specified device width or height.
 * 0.65				1.2				 Rebuilt with latest Eclipse libraries. Removed 32-bit versions.
 * 									 Bug Fix: Check for Updates was broken as a result of ericbt.com changing to https.
 * 0.66				1.2				 Bug Fix: File / Save As did not prompt user to overwrite file.
 * 0.67				1.2				 Rebuilt with latest libraries. Hopefully will fix failure to launch on Mac OSX "Big Sur".
 * 0.68				1.2				 Can now import files with no file types.
 * 0.69				1.2				 Bug Fix: If Vault 3 is maximized when closed, it will be maximized when re-launched.
 * 0.70				1.2				 Bug Fixes:
 * 										1) In previous versions (0.67-0.69), the app's window would be drawn, hidden, and re-drawn, when the app was launched.
 * 									    2) In previous versions, on Linux, the password prompt dialog did not include a title bar and could not be moved.
 * 0.71				1.2				 Additional fixes allowing Vault 3 to save and restore the maximized window state.
 * 0.72				1.2				 Rotate Photos Right / Left
 * 0.73				1.2				 Preparations for improved encryption/decription
 * 0.74				1.2				 Bug Fix: vertical slider position was not properly restored after being moved.
 * 0.75				1.2				 Bug Fix: For Mac OSX, "cannot load library: java.lang.UnsatisfiedLinkError: no sqlite4java-osx-x86_64 in java.library.path" error.
 * 0.76				1.2				 Now use Eclpise 4.18 libraries.
 * 0.77				1.2				 Bug Fix: On Linux, after displaying 1 image, images stopped displaying.
 * 0.78				1.2				 Now use version Eclipse v4.29 dependencies. File references for ant scripts auto-generated. Made an abortive attempt to add an
 * 									 OSX "aarch64" version. Problem: sqlite4 component doesn't support aarch64.
 * 0.79				1.2				 Replaced sqlite4java.jar with sqlite-jdbc-3.43.0.0.jar. Added an OSX "aarch64" version.
 * 0.80				1.3				 Cryptography updates: 256-bit keys, CBC mode, improved key generation.
 * 0.81				1.3				 Now use a custom Java runtime environment rather than requiring the user to install
 * 									 Java. Removed "Send Email" feature. Re-wrote "Send Feedback" feature. Now include
 * 									 platform parameter when retrieving current version from the website. No longer
 * 									 allow user to see previously-specified password in the Password dialog box.
 * 									 Pre-emptively do a File / New before attempting to load a new file so that if the
 * 									 load fails, a new file is displayed.
 * 0.82				1.3				 Bug Fix: In previous versions, an incorrect warning message could be displayed in the
 * 									 Settings dialog.
 * 0.83				1.3				 Now using Eclipse 4.35 libraries.
 * 0.84				1.3				 Bug Fix: In previous versions, only default font background color was used, not
 * 									 foreground color. Made default font optional.
 * 0.85				1.3				 Added Linux / 64-bit ARM version
 * 0.86				1.3				 Bug Fix: In previous versions, printing would sometimes fail with no notification
 * 									 to the user.
 * 0.87				1.3				 Bug Fix: In previous versions, on Windows, icons for some menu items did not
 *                                   render properly (Outline/Move Up and Outline/Unindent).
 * 0.88             1.3              Now (finally) use Maven.
 * 0.89             1.3              Now load (most) components from Maven remote repository rather than local repo.
 * 0.90             1.3              Allow user to choose the number of CPU cores to use to export photos to a device.
 * 0.91             1.3              1) Make all VaultDialog derived dialogs application modal. Wasn't this the case in
 *                                      the past? When did it change?
 *                                   2) Make https:// the default protocol in InsertUrlDialog.
 * 0.92             1.3              1) Moved tests to folder that Maven expects.
 *                                   2) Filter out test code in maven-shade-plugin.
 *                                   3) Don't do a mvn clean before every run.
 *                                   4) Moved sqlite and XML load and save code to separate classes.
 *                                   5) New tests.
 *                                   6) Added Mockito to tests. Removed Mockito warning.
 *                                   7) Removed ant_build_common_code.xml
 *                                   8) Can optionally include outline text in exported photos. Can specify size of this
 *                                   text.
 *                                   9) Bug Fix: In previous versions, some photos that should have been excluded in
 *                                   slideshows and exports were not excluded.
 * 0.93             1.3              Finally fixed the "saved dialog box size and position not loaded" bug?
 * 0.94             1.3              Now using Eclipse v. 4.38 components.
 * 0.95             1.3              1) Now support Windows on ARM!
 * 									 2) Bug Fix: In version 0.94, photo might not change when clicking items with
 * 									 different photos.
 * 0.96				1.3				 Save and restore dialog box location as screen coordinates, not coordinates
 * 									 relative to parent shell.
 * 0.97				1.3				 Removed ColorRegistry which is no longer necessary. Colors do not need to be
 *									 disposed anymore.
 * 0.98				1.3				 1) Users can now specify the background color of the outline on Linux systems. The
 * 									 Options / Settings dialog / Fonts & Colors tab now allows the user to configure
 * 									 both the outline and the text windows.
 * 									 2) Bug Fix: The Edit / Browse URL menu item now works when the cursor is on a URL.
 * 0.99				1.3				 1) Now using Eclipse v. 4.39 components.
 * 									 2) The app is maybe a little better behaved on Windows systems with multiple
 * 									 monitors and multiple DPI settings. But still necessary to use High DPI scaling
 * 									 override. When modal dialogs are dragged from one monitor to another one with a
 * 									 different DPI setting, the size changes inappropriately and cannot be completely
 * 									 resized. This is probably due to code in the VaultDialog class.
 *									 3) The user can no longer specify the color of an outline item when specifying the
 * 									 font. Reason: If the user specifies the color, the text of that outline item could
 * 									 be invisible on another machine with a different default text background.
 * 									 The setup program now causes control panel to display Vault 3's icon.
 * 1.00				1.3				 1) Now using Eclipse v. 4.40 components.
 * 									 2) Added "Use Dark Mode Icons" checkbox in Options / Settings /
 * 									 Fonts & Colors for Linux users. Checking this checkbox will load toolbar and menu
 * 									 item graphics that are better suited for dark mode.
 * 1.01				1.3				 Updated to Java JDK version that fixed CVE-2026-114938 aka Java4Shell. Although
 * 									 Java4Shell doesn't affect ARM CPUs, updated those versions too.
 * 1.02				1.3				 Bug Fix: In previous versions, when Vault 3 documents were printed, on Linux, the
 *                                   font size could be very small.
 * 1.03				1.3				 Users can now directly configure the printer font. In the previous version, the
 * 									 Options / Settings / Fonts & Colors / Default Text Font and Colors font was used
 * 									 for item text as well as printing.
 * 1.04				1.3				 On-Line help works now on Linux, although one cannot click F1 when a given menu
 *                                   item is selected, and see the on-line help for that menu.
 * 1.05				1.3				 Improved browsing of on-line help.
 * 1.06				1.3				 Bug Fix: In versions 1.03-1.05, if the printer font was not specified, users could
 * 									 not close the Options / Settings dialog.
 */
public class Version {
	private static final float versionNumber = 1.06f;
	private static final int copyrightYear = 2026;

	public static float getVersionNumber() {
		return versionNumber;
	}
	
	public static String getVersionNumberText() {
		return MessageFormat.format("{0,number,0.00}", versionNumber);
	}

	public static String getCopyrightYear() {
		return String.valueOf(copyrightYear);
	}
}