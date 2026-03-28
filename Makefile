# Définition des variables

JC = javac

JVM = java

JVMFLAGS = -classpath ".:lib/mariadb-java-client-3.3.2.jar:build"

JARNAME = papillon.jar

ENTRY = fr.sarahmaylee.papillon.Main

PACKAGE = build/fr/sarahmaylee/papillon

SRC = src/fr/sarahmaylee/papillon

# Compilation des fichiers .java

${PACKAGE}/Main.class ${PACKAGE}/ui/windows/MainWindow.class: ${SRC}/Main.java ${SRC}/ui/windows/MainWindow.java ${PACKAGE}/services/ReminderService.class ${PACKAGE}/ui/components/PanelBoutons.class ${PACKAGE}/ui/components/PanelFondPersonnalise.class ${PACKAGE}/ui/dialogs/AddReminderDialog.class ${PACKAGE}/ui/dialogs/SettingsDialog.class ${PACKAGE}/ui/panels/ReminderListPanel.class ${PACKAGE}/config/ApplicationConfig.class ${PACKAGE}/utils/Database.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/Main.java ${SRC}/ui/windows/MainWindow.java

################################

# Compilation des composants

${PACKAGE}/ui/components/BandeauColore.class: ${SRC}/ui/components/BandeauColore.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/BandeauColore.java

${PACKAGE}/ui/components/PanelBoutons.class: ${SRC}/ui/components/PanelBoutons.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/PanelBoutons.java

${PACKAGE}/ui/components/PanelFondPersonnalise.class: ${SRC}/ui/components/PanelFondPersonnalise.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/PanelFondPersonnalise.java

${PACKAGE}/ui/components/RadioButtonGroup.class: ${SRC}/ui/components/RadioButtonGroup.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/RadioButtonGroup.java

${PACKAGE}/ui/components/ThemeRadioButton.class: ${SRC}/ui/components/ThemeRadioButton.java ${PACKAGE}/entities/Theme.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/ThemeRadioButton.java

${PACKAGE}/ui/components/ReminderCard.class: ${SRC}/ui/components/ReminderCard.java ${PACKAGE}/entities/Reminder.class ${PACKAGE}/ui/listeners/ButtonPanelMouseListener.class ${PACKAGE}/utils/Settings.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/components/ReminderCard.java

################################

# -----------------------------#

################################

# Compilation des entities

${PACKAGE}/entities/Theme.class: ${SRC}/entities/Theme.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/entities/Theme.java

${PACKAGE}/entities/Reminder.class: ${SRC}/entities/Reminder.java ${PACKAGE}/entities/Theme.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/entities/Reminder.java

################################

# -----------------------------#

################################

# Compilation des DAO

${PACKAGE}/dao/ThemeDAO.class: ${SRC}/dao/ThemeDAO.java ${PACKAGE}/entities/Theme.class ${PACKAGE}/utils/Database.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/dao/ThemeDAO.java

${PACKAGE}/dao/SettingsDAO.class: ${SRC}/dao/SettingsDAO.java ${PACKAGE}/utils/Database.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/dao/SettingsDAO.java

${PACKAGE}/dao/ReminderDAO.class: ${SRC}/dao/ReminderDAO.java ${PACKAGE}/entities/Reminder.class ${PACKAGE}/entities/Theme.class ${PACKAGE}/dao/ThemeDAO.class ${PACKAGE}/utils/Database.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/dao/ReminderDAO.java

################################

# -----------------------------#

################################

# Compilation des services

${PACKAGE}/services/ReminderService.class: ${SRC}/services/ReminderService.java ${PACKAGE}/dao/ReminderDAO.class ${PACKAGE}/entities/Reminder.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/services/ReminderService.java

${PACKAGE}/services/SettingsService.class: ${SRC}/services/SettingsService.java ${PACKAGE}/dao/SettingsDAO.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/services/SettingsService.java

${PACKAGE}/services/ThemeService.class: ${SRC}/services/ThemeService.java ${PACKAGE}/dao/ThemeDAO.class ${PACKAGE}/entities/Theme.class ${PACKAGE}/services/ReminderService.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/services/ThemeService.java

################################

# -----------------------------#

################################

# Compilation des utilitaires

${PACKAGE}/utils/Database.class: ${SRC}/utils/Database.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/utils/Database.java

${PACKAGE}/utils/Settings.class: ${SRC}/utils/Settings.java ${PACKAGE}/services/SettingsService.class ${PACKAGE}/config/ApplicationConfig.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/utils/Settings.java

${PACKAGE}/utils/UIUtils.class: ${SRC}/utils/UIUtils.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/utils/UIUtils.java

${PACKAGE}/utils/ValidationUtils.class: ${SRC}/utils/ValidationUtils.java ${PACKAGE}/config/ApplicationConfig.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/utils/ValidationUtils.java

${PACKAGE}/config/ApplicationConfig.class: ${SRC}/config/ApplicationConfig.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/config/ApplicationConfig.java

################################

# -----------------------------#

################################

# Compilation des dialogs

${PACKAGE}/ui/dialogs/BaseReminderDialog.class: ${SRC}/ui/dialogs/BaseReminderDialog.java ${PACKAGE}/entities/Reminder.class ${PACKAGE}/entities/Theme.class ${PACKAGE}/services/ThemeService.class ${PACKAGE}/ui/components/RadioButtonGroup.class ${PACKAGE}/ui/components/ThemeRadioButton.class ${PACKAGE}/utils/ValidationUtils.class ${PACKAGE}/config/ApplicationConfig.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/dialogs/BaseReminderDialog.java

${PACKAGE}/ui/dialogs/AddReminderDialog.class: ${SRC}/ui/dialogs/AddReminderDialog.java ${PACKAGE}/ui/dialogs/BaseReminderDialog.class ${PACKAGE}/services/ReminderService.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/dialogs/AddReminderDialog.java

${PACKAGE}/ui/dialogs/EditReminderDialog.class: ${SRC}/ui/dialogs/EditReminderDialog.java ${PACKAGE}/ui/dialogs/BaseReminderDialog.class ${PACKAGE}/services/ReminderService.class ${PACKAGE}/entities/Reminder.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/dialogs/EditReminderDialog.java

${PACKAGE}/ui/dialogs/SettingsDialog.class: ${SRC}/ui/dialogs/SettingsDialog.java ${PACKAGE}/ui/panels/SettingsAppearancePanel.class ${PACKAGE}/ui/panels/SettingsThemesPanel.class ${PACKAGE}/services/ReminderService.class ${PACKAGE}/services/ThemeService.class ${PACKAGE}/utils/Settings.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/dialogs/SettingsDialog.java

${PACKAGE}/ui/dialogs/ThemeEditorDialog.class: ${SRC}/ui/dialogs/ThemeEditorDialog.java ${PACKAGE}/entities/Theme.class ${PACKAGE}/entities/Reminder.class ${PACKAGE}/ui/components/ReminderCard.class ${PACKAGE}/utils/UIUtils.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/dialogs/ThemeEditorDialog.java

################################

# -----------------------------#

################################

# Compilation des listeners

${PACKAGE}/ui/listeners/BoutonImageHoverListener.class: ${SRC}/ui/listeners/BoutonImageHoverListener.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/BoutonImageHoverListener.java

${PACKAGE}/ui/listeners/ButtonPanelMouseListener.class: ${SRC}/ui/listeners/ButtonPanelMouseListener.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ButtonPanelMouseListener.java

${PACKAGE}/ui/listeners/MainWindowListener.class: ${SRC}/ui/listeners/MainWindowListener.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/MainWindowListener.java

${PACKAGE}/ui/listeners/CardMouseListener.class: ${SRC}/ui/listeners/CardMouseListener.java ${PACKAGE}/ui/components/ReminderCard.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/CardMouseListener.java

${PACKAGE}/ui/listeners/DeleteButtonListener.class: ${SRC}/ui/listeners/DeleteButtonListener.java ${PACKAGE}/ui/components/ReminderCard.class ${PACKAGE}/services/ReminderService.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/DeleteButtonListener.java

${PACKAGE}/ui/listeners/EditButtonListener.class: ${SRC}/ui/listeners/EditButtonListener.java ${PACKAGE}/ui/components/ReminderCard.class ${PACKAGE}/services/ReminderService.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/EditButtonListener.java

${PACKAGE}/ui/listeners/MoveButtonListener.class: ${SRC}/ui/listeners/MoveButtonListener.java ${PACKAGE}/ui/components/ReminderCard.class ${PACKAGE}/services/ReminderService.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/MoveButtonListener.java

${PACKAGE}/ui/listeners/AddReminderDialogListener.class: ${SRC}/ui/listeners/AddReminderDialogListener.java ${PACKAGE}/ui/dialogs/AddReminderDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/AddReminderDialogListener.java

${PACKAGE}/ui/listeners/EditReminderDialogListener.class: ${SRC}/ui/listeners/EditReminderDialogListener.java ${PACKAGE}/ui/dialogs/EditReminderDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/EditReminderDialogListener.java

${PACKAGE}/ui/listeners/FilterCheckBoxListener.class: ${SRC}/ui/listeners/FilterCheckBoxListener.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/FilterCheckBoxListener.java

${PACKAGE}/ui/listeners/FilterThemeMouseListener.class: ${SRC}/ui/listeners/FilterThemeMouseListener.java

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/FilterThemeMouseListener.java

${PACKAGE}/ui/listeners/SettingsFontSizeListener.class: ${SRC}/ui/listeners/SettingsFontSizeListener.java ${PACKAGE}/utils/Settings.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/SettingsFontSizeListener.java

${PACKAGE}/ui/listeners/SettingsDialogListener.class: ${SRC}/ui/listeners/SettingsDialogListener.java ${PACKAGE}/ui/dialogs/SettingsDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/SettingsDialogListener.java

${PACKAGE}/ui/listeners/SettingsNavigationListener.class: ${SRC}/ui/listeners/SettingsNavigationListener.java ${PACKAGE}/ui/dialogs/SettingsDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/SettingsNavigationListener.java

${PACKAGE}/ui/listeners/ThemeActionListener.class: ${SRC}/ui/listeners/ThemeActionListener.java ${PACKAGE}/services/ThemeService.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ThemeActionListener.java

${PACKAGE}/ui/listeners/ThemeEditorDialogListener.class: ${SRC}/ui/listeners/ThemeEditorDialogListener.java ${PACKAGE}/ui/dialogs/ThemeEditorDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ThemeEditorDialogListener.java

${PACKAGE}/ui/listeners/ThemePaletteListener.class: ${SRC}/ui/listeners/ThemePaletteListener.java ${PACKAGE}/ui/dialogs/ThemeEditorDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ThemePaletteListener.java

${PACKAGE}/ui/listeners/RadioButtonGroupListener.class: ${SRC}/ui/listeners/RadioButtonGroupListener.java ${PACKAGE}/ui/components/RadioButtonGroup.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/RadioButtonGroupListener.java

${PACKAGE}/ui/listeners/ThemeRadioItemListener.class: ${SRC}/ui/listeners/ThemeRadioItemListener.java ${PACKAGE}/ui/components/ThemeRadioButton.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ThemeRadioItemListener.java

${PACKAGE}/ui/listeners/ThemeRadioMouseListener.class: ${SRC}/ui/listeners/ThemeRadioMouseListener.java ${PACKAGE}/ui/components/ThemeRadioButton.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/listeners/ThemeRadioMouseListener.java

################################

# -----------------------------#

################################

# Compilation des panels

${PACKAGE}/ui/panels/ReminderListPanel.class: ${SRC}/ui/panels/ReminderListPanel.java ${PACKAGE}/entities/Reminder.class ${PACKAGE}/services/ReminderService.class ${PACKAGE}/ui/components/ReminderCard.class ${PACKAGE}/utils/Settings.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/panels/ReminderListPanel.java

${PACKAGE}/ui/panels/SettingsAppearancePanel.class: ${SRC}/ui/panels/SettingsAppearancePanel.java ${PACKAGE}/utils/Settings.class ${PACKAGE}/ui/listeners/SettingsFontSizeListener.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/panels/SettingsAppearancePanel.java

${PACKAGE}/ui/panels/SettingsThemesPanel.class: ${SRC}/ui/panels/SettingsThemesPanel.java ${PACKAGE}/services/ThemeService.class ${PACKAGE}/entities/Theme.class ${PACKAGE}/ui/components/ThemeRadioButton.class ${PACKAGE}/ui/dialogs/ThemeEditorDialog.class

	@echo "Compiling $<..."

	@${JC} ${JCFLAGS} ${SRC}/ui/panels/SettingsThemesPanel.java

JCFLAGS = -d build -classpath "lib/mariadb-java-client-3.3.2.jar:build" -sourcepath src

# Cibles supplémentaires

run: ${PACKAGE}/Main.class

	${JVM} ${JVMFLAGS} ${ENTRY}

clean:

	rm -rf build

	rm -rf docs

# Génération du fichier .jar

jar: ${PACKAGE}/Main.class

	jar cvfm ${JARNAME} Manifest.MF -C build/ . -C lib/ . ./ressources

seedoc:

	firefox ./docs/index.html &

# Documentation JavaDoc

javadoc:

	javadoc -d docs -sourcepath src -subpackages fr.sarahmaylee.papillon -classpath lib/mariadb-java-client-3.3.2.jar
