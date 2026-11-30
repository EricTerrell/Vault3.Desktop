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

public class PreferenceKeys {
	public static final String OutlineFontString                  = "OutlineFontString";
	public static final String OutlineFontForegroundRed           = "OutlineFontForegroundRed";
	public static final String OutlineFontForegroundGreen         = "OutlineFontForegroundGreen";
	public static final String OutlineFontForegroundBlue          = "OutlineFontForegroundBlue";
	public static final String OutlineFontBackgroundRed           = "OutlineFontBackgroundRed";
	public static final String OutlineFontBackgroundGreen         = "OutlineFontBackgroundGreen";
	public static final String OutlineFontBackgroundBlue          = "OutlineFontBackgroundBlue";
	public static final String LoadFileOnStartup                  = "LoadFileOnStartup";
	public static final String LoadMostRecentlyUsedFile           = "LoadMostRecentlyUsedFile";
	public static final String DoNotAutomaticallyLoadFile         = "DoNotAutomaticallyLoadFile";
	public static final String StartupFilePath                    = "StartupFilePath";
	public static final String AutoSaveMinutes                    = "AutoSaveMinutes";
    public static final String CPUCoresForPhotoExports            = "CPUCoresForPhotoExports";
    public static final String IncludeOutlineTextInExportedPhotos = "IncludeOutlineTextInExportedPhotos";
    public static final String IncludeOutlineTextSize             = "IncludeOutlineTextSize";
	public static final String SaveOldFileWithBakType             = "SaveOldFileWithBakType";
	public static final String UseDarkModeIcons 				  = "UseDarkModeIcons";
	public static final String DefaultTextFont                    = "DefaultTextFont";
	public static final String PrinterFont                        = "PrinterFont";
	public static final String DefaultTextFontForegroundRed       = "DefaultTextFontForegroundRed";
	public static final String DefaultTextFontForegroundGreen     = "DefaultTextFontForegroundGreen";
	public static final String DefaultTextFontForegroundBlue      = "DefaultTextFontForegroundBlue";
	public static final String DefaultTextFontBackgroundRed       = "DefaultTextFontBackgroundRed";
	public static final String DefaultTextFontBackgroundGreen     = "DefaultTextFontBackgroundGreen";
	public static final String DefaultTextFontBackgroundBlue      = "DefaultTextFontBackgroundBlue";
	public static final String MostRecentlyUsedFilePath           = "MostRecentlyUsedFilePath";
	public static final String StatusBarMessageDuration           = "StatusBarMessageDuration";
	public static final String TextMarginHeight                   = "TextMarginHeight";
	public static final String TextMarginWidth                    = "TextMarginWidth";
	public static final String RandomSlideshow                    = "RandomSlideShow";
	public static final String SlideshowInterval                  = "SlideshowInterval";
	public static final String SlideshowAllItems                  = "SlideshowAllItems";
	public static final String SlideshowContinuousLoop            = "SlideshowContinuousLoop";
	public static final String PhotoExclusions                    = "PhotoExclusions";
	public static final String SlideshowFullScreen                = "SlideShowFullScreen";
	public static final String MainWindowX                        = "MainWindowX";
	public static final String MainWindowY                        = "MainWindowY";
	public static final String MainWindowWidth                    = "MainWindowWidth";
	public static final String MainWindowHeight                   = "MainWindowHeight";
	public static final String MainWindowMinimumWidth             = "MainWindowMinimumWidth";
	public static final String MainWindowMinimumHeight            = "MainWindowMinimumHeight";
	public static final String SubstitutePhotoFolder              = "SubstitutePhotoFolder";
	public static final String LoadPhotosFromOriginalLocations    = "LoadPhotosFromOriginalLocations";
	public static final String DialogMinimumWidth                 = "DialogMinimumWidth";
	public static final String DialogMinimumHeight                = "DialogMinimumHeight";
	public static final String SashWidth                          = "SashWidth";
	public static final String SashWidthLeft                      = "SashWidthLeft";
	public static final String SashWidthRight                     = "SashWidthRight";
	public static final String MaxMRUFiles                        = "MaxMRUFiles";
	public static final String MRUFile 						      = "MRUFile";
	public static final String FindReplaceFindText                = "FindText";
	public static final String FindReplaceReplaceText             = "ReplaceText";
	public static final String FindReplaceMatchWholeWord          = "FindReplaceMatchWholeWord";
	public static final String FindReplaceMatchCase               = "FindReplaceMatchCase";
	public static final String HidePasswordCharacters             = "HidePasswordCharacters";
	public static final String SecureRandomAlgorithm              = "SecureRandomAlgorithm";
	public static final String CipherAlgorithm                    = "CipherAlgorithm";
	public static final String CipherAlgorithm1_1                 = "CipherAlgorithm1_1";
	public static final String CipherAlgorithm1_3                 = "CipherAlgorithm1_3";
	public static final String KeyLength                          = "KeyLength";
	public static final String KeyLength1_1                       = "KeyLength1_1";
	public static final String KeyLength1_3                       = "KeyLength1_3";
	public static final String KeyAlgorithm1_1                    = "KeyAlgorithm1_1";
	public static final String KeyAlgorithm1_3                    = "KeyAlgorithm1_3";
	public static final String KeyAlgorithm1_3_Short			  = "KeyAlgorithm1_3_Short";
	public static final String KeyIterations                      = "KeyIterations";
	public static final String SaltLength                         = "SaltLength";
	public static final String IVLength							  = "IVLength";
	public static final String SplitMovePixels                    = "SplitMovePixels";
	public static final String URLRegex                           = "URLRegex";
	public static final String AcceptLicenseTerms                 = "AcceptLicenseTerms";
	public static final String SingletonSocketPort                = "SingletonSocketPort";
	public static final String CachePasswords                     = "CachePasswords";
	public static final String AllowMultipleInstances             = "AllowMultipleInstances";
	public static final String HorizontalSplitterWeight0          = "HorizontalSplitterWeight0";
	public static final String HorizontalSplitterWeight1          = "HorizontalSplitterWeight1";
	public static final String ImportAllFileTypes                 = "ImportAllFileTypes";
	public static final String AdvancedGraphics                   = "AdvancedGraphics";
	public static final String ExportPhotosDestFolder             = "ExportPhotosDestFolder";
	public static final String ExportPhotosDeleteFolderContents   = "ExportPhotosDeleteFolderContents";
	public static final String ExportPhotosWidth                  = "ExportPhotosWidth";
	public static final String ExportPhotosHeight                 = "ExportPhotosHeight";
	public static final String ExportPhotosTotalPhotos            = "ExportPhotosTotalPhotos";
	public static final String ExportPhotosPhotosPerFolder        = "ExportPhotosPhotosPerFolder";
	public static final String ExportPhotosShuffle                = "ExportPhotosShuffle";
	public static final String PhotoEditingProgramPath            = "PhotoEditingProgramPath";
	public static final String CheckForUpdatesAutomatically       = "CheckForUpdatesAutomatically";
	public static final String LastUpdateCheckDate                = "LastUpdateCheckDate";
	public static final String DebuggingMode                      = "DebuggingMode";
	public static final String MaxSavedSearches                   = "MaxSavedSearches";
	public static final String WarnAboutSingleInstance            = "WarnAboutSingleInstance";
	public static final String ForceUpperCasePasswords            = "ForceUpperCasePasswords";
	public static final String Vault3ForAndroidURL                = "Vault3ForAndroidURL";
	public static final String CheckForModificationsMinutes       = "CheckForModificationsMinutes";
	public static final String AlsoDeleteOutlineItem              = "AlsoDeleteOutlineItem";
	public static final String IsMainWindowMaximized              = "IsMainWindowMaximized";
}
