/*
 * Copyright 2013-2026 consulo.io
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jetbrains.yaml.formatter;

import consulo.annotation.component.ExtensionImpl;
import consulo.language.Language;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.CodeStylePage;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import consulo.yaml.localize.YAMLLocalize;
import org.jetbrains.yaml.YAMLFileType;
import org.jetbrains.yaml.YAMLLanguage;

import java.util.List;

@ExtensionImpl
public class YAMLCodeStyleProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return YAMLLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        description.group(YAMLCodeStyle.GROUP);
        description.defaults()
            .set(StandardCodeStyle.INDENT_SIZE, 2);
        // YAML does not allow tabs as an indent
        description.fixed(StandardCodeStyle.USE_TAB_CHARACTER, false);

        description.indents(List.of(StandardCodeStyle.INDENT_SIZE))
            .add(YAMLCodeStyle.INDENT_SEQUENCE_VALUE);

        description.page(StandardCodeStylePages.SPACES)
            .add(
                StandardCodeStyle.SPACE_WITHIN_BRACES,
                StandardCodeStyle.SPACE_WITHIN_BRACKETS,
                YAMLCodeStyle.SPACE_BEFORE_COLON
            );

        description.page(StandardCodeStylePages.WRAPPING)
            .add(
                YAMLCodeStyle.ALIGN_VALUES_PROPERTIES,
                YAMLCodeStyle.SEQUENCE_ON_NEW_LINE,
                YAMLCodeStyle.BLOCK_MAPPING_ON_NEW_LINE
            );

        for (CodeStylePage page : description.getPages()) {
            page.sample(YAMLLocalize.codestyleSample(), YAMLFileType.YML);
        }

        description.page(StandardCodeStylePages.CODE_GENERATION)
            .add(YAMLCodeStyle.AUTOINSERT_SEQUENCE_MARKER);
    }
}
