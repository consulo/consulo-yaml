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

import consulo.language.codeStyle.localize.CodeStyleLocalize;
import consulo.language.codeStyle.property.CodeStyleChoice;
import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStylePropertyGroup;
import consulo.yaml.localize.YAMLLocalize;
import org.jetbrains.yaml.YAMLLanguage;

import java.util.List;

public final class YAMLCodeStyle {
    public static final CodeStylePropertyGroup GROUP = CodeStylePropertyGroup.create(YAMLLanguage.INSTANCE.getID());

    private static final List<CodeStyleChoice<YAMLValuesAlignment>> ALIGNMENTS = List.of(
        new CodeStyleChoice<>(
            YAMLValuesAlignment.DO_NOT_ALIGN,
            "do_not_align",
            YAMLLocalize.codestyleAlignOptionsNo(),
            List.of("0")
        ),
        new CodeStyleChoice<>(
            YAMLValuesAlignment.ALIGN_ON_VALUE,
            "on_value",
            YAMLLocalize.codestyleAlignOptionsValue(),
            List.of("1")
        ),
        new CodeStyleChoice<>(
            YAMLValuesAlignment.ALIGN_ON_COLON,
            "on_colon",
            YAMLLocalize.codestyleAlignOptionsColon(),
            List.of("2")
        )
    );

    public static final CodeStyleProperty<YAMLValuesAlignment> ALIGN_VALUES_PROPERTIES =
        GROUP.choice("ALIGN_VALUES_PROPERTIES", ALIGNMENTS)
            .title(YAMLLocalize.codestyleAlignValues())
            .section(YAMLLocalize.codestyleAlignValues())
            .build();

    public static final CodeStyleProperty<Boolean> INDENT_SEQUENCE_VALUE = GROUP.bool("INDENT_SEQUENCE_VALUE")
        .title(YAMLLocalize.codestyleIndentSequenceValue())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SEQUENCE_ON_NEW_LINE = GROUP.bool("SEQUENCE_ON_NEW_LINE")
        .title(YAMLLocalize.codestyleSequenceOnNewLine())
        .section(YAMLLocalize.codestyleGroupSequenceValue())
        .build();

    public static final CodeStyleProperty<Boolean> BLOCK_MAPPING_ON_NEW_LINE = GROUP.bool("BLOCK_MAPPING_ON_NEW_LINE")
        .title(YAMLLocalize.codestyleBlockMappingOnNewLine())
        .section(YAMLLocalize.codestyleGroupSequenceValue())
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_COLON = GROUP.bool("SPACE_BEFORE_COLON")
        .title(YAMLLocalize.codestyleLabelBefore())
        .section(CodeStyleLocalize.groupSpacesOther())
        .build();

    /**
     * Whether editor should automatically insert hyphen on Enter for subsequent (non-first) items
     */
    public static final CodeStyleProperty<Boolean> AUTOINSERT_SEQUENCE_MARKER = GROUP.bool("AUTOINSERT_SEQUENCE_MARKER")
        .title(YAMLLocalize.codestyleAutoinsertSequenceMarker())
        .defaultValue(true)
        .build();

    private YAMLCodeStyle() {
    }
}
