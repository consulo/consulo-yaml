/**
 * @author VISTALL
 * @since 29-Jul-22
 */
module org.jetbrains.plugins.yaml.api {
    requires consulo.language.ui.api;
    requires consulo.language.code.style.api;
    requires consulo.language.impl;
    requires consulo.language.spellchecker.api;
    requires consulo.language.editor.ui.api;

    requires it.unimi.dsi.fastutil;

    exports consulo.yaml;
    exports consulo.yaml.icon;
    exports consulo.yaml.localize;

    exports org.jetbrains.yaml;
    exports org.jetbrains.yaml.lexer;
    exports org.jetbrains.yaml.psi;

    exports org.jetbrains.yaml.meta.model to org.jetbrains.plugins.yaml;
    exports org.jetbrains.yaml.psi.impl to org.jetbrains.plugins.yaml, org.jetbrains.plugins.yaml.json.schema;
    exports org.jetbrains.yaml.resolve to org.jetbrains.plugins.yaml;

    opens org.jetbrains.yaml.resolve to consulo.application.impl;
}
