/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SubtitleTemplate extends AbstractModel {

    /**
    * <p>模板 ID 。 CreateSubtitleTemplate 时，此参数不传。<br>ModifySubtitleTemplate 时，此参数必传。</p>
    */
    @SerializedName("TemplateId")
    @Expose
    private Long TemplateId;

    /**
    * <p>模板名称。 CreateSubtitleTemplate 必填。前缀必须为subtitle ，名称总长度为9-38字节。</p>
    */
    @SerializedName("TemplateName")
    @Expose
    private String TemplateName;

    /**
    * <p>字幕描述信息。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>字体。</p>
    */
    @SerializedName("Font")
    @Expose
    private String Font;

    /**
    * <p>字体颜色。</p>
    */
    @SerializedName("FontColor")
    @Expose
    private String FontColor;

    /**
    * <p>是否展示背景框。0：不展示；3：展示。</p>
    */
    @SerializedName("DisplayBackgroundBox")
    @Expose
    private Long DisplayBackgroundBox;

    /**
    * <p>水平距离。</p>
    */
    @SerializedName("XPositionPercent")
    @Expose
    private Long XPositionPercent;

    /**
    * <p>垂直距离。</p>
    */
    @SerializedName("YPositionPercent")
    @Expose
    private Long YPositionPercent;

    /**
    * <p>最大显示行数。</p>
    */
    @SerializedName("MaxLines")
    @Expose
    private Long MaxLines;

    /**
    * <p>每行最大字数。</p>
    */
    @SerializedName("MaxWordsPerLine")
    @Expose
    private Long MaxWordsPerLine;

    /**
    * <p>预览内容。</p>
    */
    @SerializedName("PreviewContent")
    @Expose
    private String PreviewContent;

    /**
    * <p>预览窗口宽。</p>
    */
    @SerializedName("PreviewWindowWidth")
    @Expose
    private Long PreviewWindowWidth;

    /**
    * <p>预览窗口高。</p>
    */
    @SerializedName("PreviewWindowHeight")
    @Expose
    private Long PreviewWindowHeight;

    /**
    * <p>背景框颜色。</p>
    */
    @SerializedName("BackgroundBoxColor")
    @Expose
    private Long BackgroundBoxColor;

    /**
    * <p>背景框不透明度：0表示完全透明，100表示完全不透明。</p>
    */
    @SerializedName("BackgroundBoxAlpha")
    @Expose
    private Long BackgroundBoxAlpha;

    /**
    * <p>音视频源的语言类型。<br>zh（中文）、en（英语）、ja（日语）、ko（韩语）。</p>
    */
    @SerializedName("SourceLanguage")
    @Expose
    private String SourceLanguage;

    /**
    * <p>目标语言。</p>
    */
    @SerializedName("TargetLanguage")
    @Expose
    private String [] TargetLanguage;

    /**
    * <p>int</p><p>默认值：0</p><p>模式：0.字幕、1.字幕+同声传译。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>翻译字幕字体。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TranslateSubtitleFont")
    @Expose
    private String TranslateSubtitleFont;

    /**
    * <p>翻译字体的颜色。</p>
    */
    @SerializedName("TranslateSubtitleFontColor")
    @Expose
    private Long TranslateSubtitleFontColor;

    /**
    * <p>字幕展示效果。1:延时稳态展示; 2.实时动态展示。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DisplayMode")
    @Expose
    private Long DisplayMode;

    /**
    * <p>字幕延迟展示时间,单位毫秒,只当display_mode为1时生效。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DelayTimeMS")
    @Expose
    private Long DelayTimeMS;

    /**
    * <p>热词 ID 。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HotWordsConfID")
    @Expose
    private Long HotWordsConfID;

    /**
    * <p>术语库id。</p>
    */
    @SerializedName("TermBaseConfID")
    @Expose
    private Long TermBaseConfID;

    /**
    * <p>字幕背景类型, 1:预置样式, 2:自定义上传。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroundType")
    @Expose
    private Long BackgroundType;

    /**
    * <p>文本框的宽度占视频总宽度的百分比，范围是0-100。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TextBoxWidthPercent")
    @Expose
    private Long TextBoxWidthPercent;

    /**
    * <p>背景图片的url，图片上传到cos后的地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroudPicURL")
    @Expose
    private String BackgroudPicURL;

    /**
    * <p>背景图片距 字幕内容最左侧的距离 占视频总宽度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroundPicXPositionPercent")
    @Expose
    private Long BackgroundPicXPositionPercent;

    /**
    * <p>背景图片距 字幕内容最左上角的距离 占视频总高度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroundPicYPositionPercent")
    @Expose
    private Long BackgroundPicYPositionPercent;

    /**
    * <p>背景图片的宽度占字幕总宽度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroundPicWidthPercent")
    @Expose
    private Long BackgroundPicWidthPercent;

    /**
    * <p>背景图片的高度占字幕总高度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackgroundPicHeightPercent")
    @Expose
    private Long BackgroundPicHeightPercent;

    /**
    * <p>文本框与左侧的距离占视频总宽度的百分比，范围是0-10000</p>
    */
    @SerializedName("TextBoxXPositionPercent")
    @Expose
    private Long TextBoxXPositionPercent;

    /**
    * <p>文本框与底部的距离占视频总高度的百分比，范围是0-10000</p>
    */
    @SerializedName("TextBoxYPositionPercent")
    @Expose
    private Long TextBoxYPositionPercent;

    /**
    * <p>实时声译音色id,具体值需要参考腾讯云语音合成(TTS)服务支持的音色id列表。1代表同声的音色。</p>
    */
    @SerializedName("AudioTranslationVoiceType")
    @Expose
    private Long AudioTranslationVoiceType;

    /**
    * <p>绑定的审核模板id</p><p>默认值：0</p><p>默认为0，代表没有绑定审核模板</p>
    */
    @SerializedName("AuditConfId")
    @Expose
    private Long AuditConfId;

    /**
    * <p>绑定的审核模板的biztype</p>
    */
    @SerializedName("AudioTextBizType")
    @Expose
    private String AudioTextBizType;

    /**
    * <p>字幕模式</p><p>枚举值：</p><ul><li>hardsub： 压制字幕（硬字幕，默认）</li><li>softsub： 外挂字幕（HLS + WebVTT)</li></ul><p>默认值：hardsub</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>单语或双语选项</p><p>枚举值：</p><ul><li>mono： 单语字幕</li><li>dual： 双语字幕</li></ul><p>默认值：mono</p>
    */
    @SerializedName("SubtitleLangType")
    @Expose
    private String SubtitleLangType;

    /**
     * Get <p>模板 ID 。 CreateSubtitleTemplate 时，此参数不传。<br>ModifySubtitleTemplate 时，此参数必传。</p> 
     * @return TemplateId <p>模板 ID 。 CreateSubtitleTemplate 时，此参数不传。<br>ModifySubtitleTemplate 时，此参数必传。</p>
     */
    public Long getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set <p>模板 ID 。 CreateSubtitleTemplate 时，此参数不传。<br>ModifySubtitleTemplate 时，此参数必传。</p>
     * @param TemplateId <p>模板 ID 。 CreateSubtitleTemplate 时，此参数不传。<br>ModifySubtitleTemplate 时，此参数必传。</p>
     */
    public void setTemplateId(Long TemplateId) {
        this.TemplateId = TemplateId;
    }

    /**
     * Get <p>模板名称。 CreateSubtitleTemplate 必填。前缀必须为subtitle ，名称总长度为9-38字节。</p> 
     * @return TemplateName <p>模板名称。 CreateSubtitleTemplate 必填。前缀必须为subtitle ，名称总长度为9-38字节。</p>
     */
    public String getTemplateName() {
        return this.TemplateName;
    }

    /**
     * Set <p>模板名称。 CreateSubtitleTemplate 必填。前缀必须为subtitle ，名称总长度为9-38字节。</p>
     * @param TemplateName <p>模板名称。 CreateSubtitleTemplate 必填。前缀必须为subtitle ，名称总长度为9-38字节。</p>
     */
    public void setTemplateName(String TemplateName) {
        this.TemplateName = TemplateName;
    }

    /**
     * Get <p>字幕描述信息。</p> 
     * @return Description <p>字幕描述信息。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>字幕描述信息。</p>
     * @param Description <p>字幕描述信息。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>字体。</p> 
     * @return Font <p>字体。</p>
     */
    public String getFont() {
        return this.Font;
    }

    /**
     * Set <p>字体。</p>
     * @param Font <p>字体。</p>
     */
    public void setFont(String Font) {
        this.Font = Font;
    }

    /**
     * Get <p>字体颜色。</p> 
     * @return FontColor <p>字体颜色。</p>
     */
    public String getFontColor() {
        return this.FontColor;
    }

    /**
     * Set <p>字体颜色。</p>
     * @param FontColor <p>字体颜色。</p>
     */
    public void setFontColor(String FontColor) {
        this.FontColor = FontColor;
    }

    /**
     * Get <p>是否展示背景框。0：不展示；3：展示。</p> 
     * @return DisplayBackgroundBox <p>是否展示背景框。0：不展示；3：展示。</p>
     */
    public Long getDisplayBackgroundBox() {
        return this.DisplayBackgroundBox;
    }

    /**
     * Set <p>是否展示背景框。0：不展示；3：展示。</p>
     * @param DisplayBackgroundBox <p>是否展示背景框。0：不展示；3：展示。</p>
     */
    public void setDisplayBackgroundBox(Long DisplayBackgroundBox) {
        this.DisplayBackgroundBox = DisplayBackgroundBox;
    }

    /**
     * Get <p>水平距离。</p> 
     * @return XPositionPercent <p>水平距离。</p>
     */
    public Long getXPositionPercent() {
        return this.XPositionPercent;
    }

    /**
     * Set <p>水平距离。</p>
     * @param XPositionPercent <p>水平距离。</p>
     */
    public void setXPositionPercent(Long XPositionPercent) {
        this.XPositionPercent = XPositionPercent;
    }

    /**
     * Get <p>垂直距离。</p> 
     * @return YPositionPercent <p>垂直距离。</p>
     */
    public Long getYPositionPercent() {
        return this.YPositionPercent;
    }

    /**
     * Set <p>垂直距离。</p>
     * @param YPositionPercent <p>垂直距离。</p>
     */
    public void setYPositionPercent(Long YPositionPercent) {
        this.YPositionPercent = YPositionPercent;
    }

    /**
     * Get <p>最大显示行数。</p> 
     * @return MaxLines <p>最大显示行数。</p>
     */
    public Long getMaxLines() {
        return this.MaxLines;
    }

    /**
     * Set <p>最大显示行数。</p>
     * @param MaxLines <p>最大显示行数。</p>
     */
    public void setMaxLines(Long MaxLines) {
        this.MaxLines = MaxLines;
    }

    /**
     * Get <p>每行最大字数。</p> 
     * @return MaxWordsPerLine <p>每行最大字数。</p>
     */
    public Long getMaxWordsPerLine() {
        return this.MaxWordsPerLine;
    }

    /**
     * Set <p>每行最大字数。</p>
     * @param MaxWordsPerLine <p>每行最大字数。</p>
     */
    public void setMaxWordsPerLine(Long MaxWordsPerLine) {
        this.MaxWordsPerLine = MaxWordsPerLine;
    }

    /**
     * Get <p>预览内容。</p> 
     * @return PreviewContent <p>预览内容。</p>
     */
    public String getPreviewContent() {
        return this.PreviewContent;
    }

    /**
     * Set <p>预览内容。</p>
     * @param PreviewContent <p>预览内容。</p>
     */
    public void setPreviewContent(String PreviewContent) {
        this.PreviewContent = PreviewContent;
    }

    /**
     * Get <p>预览窗口宽。</p> 
     * @return PreviewWindowWidth <p>预览窗口宽。</p>
     */
    public Long getPreviewWindowWidth() {
        return this.PreviewWindowWidth;
    }

    /**
     * Set <p>预览窗口宽。</p>
     * @param PreviewWindowWidth <p>预览窗口宽。</p>
     */
    public void setPreviewWindowWidth(Long PreviewWindowWidth) {
        this.PreviewWindowWidth = PreviewWindowWidth;
    }

    /**
     * Get <p>预览窗口高。</p> 
     * @return PreviewWindowHeight <p>预览窗口高。</p>
     */
    public Long getPreviewWindowHeight() {
        return this.PreviewWindowHeight;
    }

    /**
     * Set <p>预览窗口高。</p>
     * @param PreviewWindowHeight <p>预览窗口高。</p>
     */
    public void setPreviewWindowHeight(Long PreviewWindowHeight) {
        this.PreviewWindowHeight = PreviewWindowHeight;
    }

    /**
     * Get <p>背景框颜色。</p> 
     * @return BackgroundBoxColor <p>背景框颜色。</p>
     */
    public Long getBackgroundBoxColor() {
        return this.BackgroundBoxColor;
    }

    /**
     * Set <p>背景框颜色。</p>
     * @param BackgroundBoxColor <p>背景框颜色。</p>
     */
    public void setBackgroundBoxColor(Long BackgroundBoxColor) {
        this.BackgroundBoxColor = BackgroundBoxColor;
    }

    /**
     * Get <p>背景框不透明度：0表示完全透明，100表示完全不透明。</p> 
     * @return BackgroundBoxAlpha <p>背景框不透明度：0表示完全透明，100表示完全不透明。</p>
     */
    public Long getBackgroundBoxAlpha() {
        return this.BackgroundBoxAlpha;
    }

    /**
     * Set <p>背景框不透明度：0表示完全透明，100表示完全不透明。</p>
     * @param BackgroundBoxAlpha <p>背景框不透明度：0表示完全透明，100表示完全不透明。</p>
     */
    public void setBackgroundBoxAlpha(Long BackgroundBoxAlpha) {
        this.BackgroundBoxAlpha = BackgroundBoxAlpha;
    }

    /**
     * Get <p>音视频源的语言类型。<br>zh（中文）、en（英语）、ja（日语）、ko（韩语）。</p> 
     * @return SourceLanguage <p>音视频源的语言类型。<br>zh（中文）、en（英语）、ja（日语）、ko（韩语）。</p>
     */
    public String getSourceLanguage() {
        return this.SourceLanguage;
    }

    /**
     * Set <p>音视频源的语言类型。<br>zh（中文）、en（英语）、ja（日语）、ko（韩语）。</p>
     * @param SourceLanguage <p>音视频源的语言类型。<br>zh（中文）、en（英语）、ja（日语）、ko（韩语）。</p>
     */
    public void setSourceLanguage(String SourceLanguage) {
        this.SourceLanguage = SourceLanguage;
    }

    /**
     * Get <p>目标语言。</p> 
     * @return TargetLanguage <p>目标语言。</p>
     */
    public String [] getTargetLanguage() {
        return this.TargetLanguage;
    }

    /**
     * Set <p>目标语言。</p>
     * @param TargetLanguage <p>目标语言。</p>
     */
    public void setTargetLanguage(String [] TargetLanguage) {
        this.TargetLanguage = TargetLanguage;
    }

    /**
     * Get <p>int</p><p>默认值：0</p><p>模式：0.字幕、1.字幕+同声传译。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type <p>int</p><p>默认值：0</p><p>模式：0.字幕、1.字幕+同声传译。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>int</p><p>默认值：0</p><p>模式：0.字幕、1.字幕+同声传译。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type <p>int</p><p>默认值：0</p><p>模式：0.字幕、1.字幕+同声传译。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>翻译字幕字体。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TranslateSubtitleFont <p>翻译字幕字体。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTranslateSubtitleFont() {
        return this.TranslateSubtitleFont;
    }

    /**
     * Set <p>翻译字幕字体。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TranslateSubtitleFont <p>翻译字幕字体。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTranslateSubtitleFont(String TranslateSubtitleFont) {
        this.TranslateSubtitleFont = TranslateSubtitleFont;
    }

    /**
     * Get <p>翻译字体的颜色。</p> 
     * @return TranslateSubtitleFontColor <p>翻译字体的颜色。</p>
     */
    public Long getTranslateSubtitleFontColor() {
        return this.TranslateSubtitleFontColor;
    }

    /**
     * Set <p>翻译字体的颜色。</p>
     * @param TranslateSubtitleFontColor <p>翻译字体的颜色。</p>
     */
    public void setTranslateSubtitleFontColor(Long TranslateSubtitleFontColor) {
        this.TranslateSubtitleFontColor = TranslateSubtitleFontColor;
    }

    /**
     * Get <p>字幕展示效果。1:延时稳态展示; 2.实时动态展示。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DisplayMode <p>字幕展示效果。1:延时稳态展示; 2.实时动态展示。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDisplayMode() {
        return this.DisplayMode;
    }

    /**
     * Set <p>字幕展示效果。1:延时稳态展示; 2.实时动态展示。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DisplayMode <p>字幕展示效果。1:延时稳态展示; 2.实时动态展示。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDisplayMode(Long DisplayMode) {
        this.DisplayMode = DisplayMode;
    }

    /**
     * Get <p>字幕延迟展示时间,单位毫秒,只当display_mode为1时生效。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DelayTimeMS <p>字幕延迟展示时间,单位毫秒,只当display_mode为1时生效。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDelayTimeMS() {
        return this.DelayTimeMS;
    }

    /**
     * Set <p>字幕延迟展示时间,单位毫秒,只当display_mode为1时生效。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DelayTimeMS <p>字幕延迟展示时间,单位毫秒,只当display_mode为1时生效。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDelayTimeMS(Long DelayTimeMS) {
        this.DelayTimeMS = DelayTimeMS;
    }

    /**
     * Get <p>热词 ID 。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HotWordsConfID <p>热词 ID 。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getHotWordsConfID() {
        return this.HotWordsConfID;
    }

    /**
     * Set <p>热词 ID 。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HotWordsConfID <p>热词 ID 。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHotWordsConfID(Long HotWordsConfID) {
        this.HotWordsConfID = HotWordsConfID;
    }

    /**
     * Get <p>术语库id。</p> 
     * @return TermBaseConfID <p>术语库id。</p>
     */
    public Long getTermBaseConfID() {
        return this.TermBaseConfID;
    }

    /**
     * Set <p>术语库id。</p>
     * @param TermBaseConfID <p>术语库id。</p>
     */
    public void setTermBaseConfID(Long TermBaseConfID) {
        this.TermBaseConfID = TermBaseConfID;
    }

    /**
     * Get <p>字幕背景类型, 1:预置样式, 2:自定义上传。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroundType <p>字幕背景类型, 1:预置样式, 2:自定义上传。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackgroundType() {
        return this.BackgroundType;
    }

    /**
     * Set <p>字幕背景类型, 1:预置样式, 2:自定义上传。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroundType <p>字幕背景类型, 1:预置样式, 2:自定义上传。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroundType(Long BackgroundType) {
        this.BackgroundType = BackgroundType;
    }

    /**
     * Get <p>文本框的宽度占视频总宽度的百分比，范围是0-100。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TextBoxWidthPercent <p>文本框的宽度占视频总宽度的百分比，范围是0-100。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTextBoxWidthPercent() {
        return this.TextBoxWidthPercent;
    }

    /**
     * Set <p>文本框的宽度占视频总宽度的百分比，范围是0-100。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TextBoxWidthPercent <p>文本框的宽度占视频总宽度的百分比，范围是0-100。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTextBoxWidthPercent(Long TextBoxWidthPercent) {
        this.TextBoxWidthPercent = TextBoxWidthPercent;
    }

    /**
     * Get <p>背景图片的url，图片上传到cos后的地址。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroudPicURL <p>背景图片的url，图片上传到cos后的地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBackgroudPicURL() {
        return this.BackgroudPicURL;
    }

    /**
     * Set <p>背景图片的url，图片上传到cos后的地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroudPicURL <p>背景图片的url，图片上传到cos后的地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroudPicURL(String BackgroudPicURL) {
        this.BackgroudPicURL = BackgroudPicURL;
    }

    /**
     * Get <p>背景图片距 字幕内容最左侧的距离 占视频总宽度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroundPicXPositionPercent <p>背景图片距 字幕内容最左侧的距离 占视频总宽度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackgroundPicXPositionPercent() {
        return this.BackgroundPicXPositionPercent;
    }

    /**
     * Set <p>背景图片距 字幕内容最左侧的距离 占视频总宽度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroundPicXPositionPercent <p>背景图片距 字幕内容最左侧的距离 占视频总宽度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroundPicXPositionPercent(Long BackgroundPicXPositionPercent) {
        this.BackgroundPicXPositionPercent = BackgroundPicXPositionPercent;
    }

    /**
     * Get <p>背景图片距 字幕内容最左上角的距离 占视频总高度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroundPicYPositionPercent <p>背景图片距 字幕内容最左上角的距离 占视频总高度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackgroundPicYPositionPercent() {
        return this.BackgroundPicYPositionPercent;
    }

    /**
     * Set <p>背景图片距 字幕内容最左上角的距离 占视频总高度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroundPicYPositionPercent <p>背景图片距 字幕内容最左上角的距离 占视频总高度的百分比 范围是-10000-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroundPicYPositionPercent(Long BackgroundPicYPositionPercent) {
        this.BackgroundPicYPositionPercent = BackgroundPicYPositionPercent;
    }

    /**
     * Get <p>背景图片的宽度占字幕总宽度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroundPicWidthPercent <p>背景图片的宽度占字幕总宽度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackgroundPicWidthPercent() {
        return this.BackgroundPicWidthPercent;
    }

    /**
     * Set <p>背景图片的宽度占字幕总宽度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroundPicWidthPercent <p>背景图片的宽度占字幕总宽度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroundPicWidthPercent(Long BackgroundPicWidthPercent) {
        this.BackgroundPicWidthPercent = BackgroundPicWidthPercent;
    }

    /**
     * Get <p>背景图片的高度占字幕总高度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackgroundPicHeightPercent <p>背景图片的高度占字幕总高度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackgroundPicHeightPercent() {
        return this.BackgroundPicHeightPercent;
    }

    /**
     * Set <p>背景图片的高度占字幕总高度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackgroundPicHeightPercent <p>背景图片的高度占字幕总高度的百分比，范围是0-10000。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackgroundPicHeightPercent(Long BackgroundPicHeightPercent) {
        this.BackgroundPicHeightPercent = BackgroundPicHeightPercent;
    }

    /**
     * Get <p>文本框与左侧的距离占视频总宽度的百分比，范围是0-10000</p> 
     * @return TextBoxXPositionPercent <p>文本框与左侧的距离占视频总宽度的百分比，范围是0-10000</p>
     */
    public Long getTextBoxXPositionPercent() {
        return this.TextBoxXPositionPercent;
    }

    /**
     * Set <p>文本框与左侧的距离占视频总宽度的百分比，范围是0-10000</p>
     * @param TextBoxXPositionPercent <p>文本框与左侧的距离占视频总宽度的百分比，范围是0-10000</p>
     */
    public void setTextBoxXPositionPercent(Long TextBoxXPositionPercent) {
        this.TextBoxXPositionPercent = TextBoxXPositionPercent;
    }

    /**
     * Get <p>文本框与底部的距离占视频总高度的百分比，范围是0-10000</p> 
     * @return TextBoxYPositionPercent <p>文本框与底部的距离占视频总高度的百分比，范围是0-10000</p>
     */
    public Long getTextBoxYPositionPercent() {
        return this.TextBoxYPositionPercent;
    }

    /**
     * Set <p>文本框与底部的距离占视频总高度的百分比，范围是0-10000</p>
     * @param TextBoxYPositionPercent <p>文本框与底部的距离占视频总高度的百分比，范围是0-10000</p>
     */
    public void setTextBoxYPositionPercent(Long TextBoxYPositionPercent) {
        this.TextBoxYPositionPercent = TextBoxYPositionPercent;
    }

    /**
     * Get <p>实时声译音色id,具体值需要参考腾讯云语音合成(TTS)服务支持的音色id列表。1代表同声的音色。</p> 
     * @return AudioTranslationVoiceType <p>实时声译音色id,具体值需要参考腾讯云语音合成(TTS)服务支持的音色id列表。1代表同声的音色。</p>
     */
    public Long getAudioTranslationVoiceType() {
        return this.AudioTranslationVoiceType;
    }

    /**
     * Set <p>实时声译音色id,具体值需要参考腾讯云语音合成(TTS)服务支持的音色id列表。1代表同声的音色。</p>
     * @param AudioTranslationVoiceType <p>实时声译音色id,具体值需要参考腾讯云语音合成(TTS)服务支持的音色id列表。1代表同声的音色。</p>
     */
    public void setAudioTranslationVoiceType(Long AudioTranslationVoiceType) {
        this.AudioTranslationVoiceType = AudioTranslationVoiceType;
    }

    /**
     * Get <p>绑定的审核模板id</p><p>默认值：0</p><p>默认为0，代表没有绑定审核模板</p> 
     * @return AuditConfId <p>绑定的审核模板id</p><p>默认值：0</p><p>默认为0，代表没有绑定审核模板</p>
     */
    public Long getAuditConfId() {
        return this.AuditConfId;
    }

    /**
     * Set <p>绑定的审核模板id</p><p>默认值：0</p><p>默认为0，代表没有绑定审核模板</p>
     * @param AuditConfId <p>绑定的审核模板id</p><p>默认值：0</p><p>默认为0，代表没有绑定审核模板</p>
     */
    public void setAuditConfId(Long AuditConfId) {
        this.AuditConfId = AuditConfId;
    }

    /**
     * Get <p>绑定的审核模板的biztype</p> 
     * @return AudioTextBizType <p>绑定的审核模板的biztype</p>
     */
    public String getAudioTextBizType() {
        return this.AudioTextBizType;
    }

    /**
     * Set <p>绑定的审核模板的biztype</p>
     * @param AudioTextBizType <p>绑定的审核模板的biztype</p>
     */
    public void setAudioTextBizType(String AudioTextBizType) {
        this.AudioTextBizType = AudioTextBizType;
    }

    /**
     * Get <p>字幕模式</p><p>枚举值：</p><ul><li>hardsub： 压制字幕（硬字幕，默认）</li><li>softsub： 外挂字幕（HLS + WebVTT)</li></ul><p>默认值：hardsub</p> 
     * @return Mode <p>字幕模式</p><p>枚举值：</p><ul><li>hardsub： 压制字幕（硬字幕，默认）</li><li>softsub： 外挂字幕（HLS + WebVTT)</li></ul><p>默认值：hardsub</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>字幕模式</p><p>枚举值：</p><ul><li>hardsub： 压制字幕（硬字幕，默认）</li><li>softsub： 外挂字幕（HLS + WebVTT)</li></ul><p>默认值：hardsub</p>
     * @param Mode <p>字幕模式</p><p>枚举值：</p><ul><li>hardsub： 压制字幕（硬字幕，默认）</li><li>softsub： 外挂字幕（HLS + WebVTT)</li></ul><p>默认值：hardsub</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>单语或双语选项</p><p>枚举值：</p><ul><li>mono： 单语字幕</li><li>dual： 双语字幕</li></ul><p>默认值：mono</p> 
     * @return SubtitleLangType <p>单语或双语选项</p><p>枚举值：</p><ul><li>mono： 单语字幕</li><li>dual： 双语字幕</li></ul><p>默认值：mono</p>
     */
    public String getSubtitleLangType() {
        return this.SubtitleLangType;
    }

    /**
     * Set <p>单语或双语选项</p><p>枚举值：</p><ul><li>mono： 单语字幕</li><li>dual： 双语字幕</li></ul><p>默认值：mono</p>
     * @param SubtitleLangType <p>单语或双语选项</p><p>枚举值：</p><ul><li>mono： 单语字幕</li><li>dual： 双语字幕</li></ul><p>默认值：mono</p>
     */
    public void setSubtitleLangType(String SubtitleLangType) {
        this.SubtitleLangType = SubtitleLangType;
    }

    public SubtitleTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubtitleTemplate(SubtitleTemplate source) {
        if (source.TemplateId != null) {
            this.TemplateId = new Long(source.TemplateId);
        }
        if (source.TemplateName != null) {
            this.TemplateName = new String(source.TemplateName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Font != null) {
            this.Font = new String(source.Font);
        }
        if (source.FontColor != null) {
            this.FontColor = new String(source.FontColor);
        }
        if (source.DisplayBackgroundBox != null) {
            this.DisplayBackgroundBox = new Long(source.DisplayBackgroundBox);
        }
        if (source.XPositionPercent != null) {
            this.XPositionPercent = new Long(source.XPositionPercent);
        }
        if (source.YPositionPercent != null) {
            this.YPositionPercent = new Long(source.YPositionPercent);
        }
        if (source.MaxLines != null) {
            this.MaxLines = new Long(source.MaxLines);
        }
        if (source.MaxWordsPerLine != null) {
            this.MaxWordsPerLine = new Long(source.MaxWordsPerLine);
        }
        if (source.PreviewContent != null) {
            this.PreviewContent = new String(source.PreviewContent);
        }
        if (source.PreviewWindowWidth != null) {
            this.PreviewWindowWidth = new Long(source.PreviewWindowWidth);
        }
        if (source.PreviewWindowHeight != null) {
            this.PreviewWindowHeight = new Long(source.PreviewWindowHeight);
        }
        if (source.BackgroundBoxColor != null) {
            this.BackgroundBoxColor = new Long(source.BackgroundBoxColor);
        }
        if (source.BackgroundBoxAlpha != null) {
            this.BackgroundBoxAlpha = new Long(source.BackgroundBoxAlpha);
        }
        if (source.SourceLanguage != null) {
            this.SourceLanguage = new String(source.SourceLanguage);
        }
        if (source.TargetLanguage != null) {
            this.TargetLanguage = new String[source.TargetLanguage.length];
            for (int i = 0; i < source.TargetLanguage.length; i++) {
                this.TargetLanguage[i] = new String(source.TargetLanguage[i]);
            }
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.TranslateSubtitleFont != null) {
            this.TranslateSubtitleFont = new String(source.TranslateSubtitleFont);
        }
        if (source.TranslateSubtitleFontColor != null) {
            this.TranslateSubtitleFontColor = new Long(source.TranslateSubtitleFontColor);
        }
        if (source.DisplayMode != null) {
            this.DisplayMode = new Long(source.DisplayMode);
        }
        if (source.DelayTimeMS != null) {
            this.DelayTimeMS = new Long(source.DelayTimeMS);
        }
        if (source.HotWordsConfID != null) {
            this.HotWordsConfID = new Long(source.HotWordsConfID);
        }
        if (source.TermBaseConfID != null) {
            this.TermBaseConfID = new Long(source.TermBaseConfID);
        }
        if (source.BackgroundType != null) {
            this.BackgroundType = new Long(source.BackgroundType);
        }
        if (source.TextBoxWidthPercent != null) {
            this.TextBoxWidthPercent = new Long(source.TextBoxWidthPercent);
        }
        if (source.BackgroudPicURL != null) {
            this.BackgroudPicURL = new String(source.BackgroudPicURL);
        }
        if (source.BackgroundPicXPositionPercent != null) {
            this.BackgroundPicXPositionPercent = new Long(source.BackgroundPicXPositionPercent);
        }
        if (source.BackgroundPicYPositionPercent != null) {
            this.BackgroundPicYPositionPercent = new Long(source.BackgroundPicYPositionPercent);
        }
        if (source.BackgroundPicWidthPercent != null) {
            this.BackgroundPicWidthPercent = new Long(source.BackgroundPicWidthPercent);
        }
        if (source.BackgroundPicHeightPercent != null) {
            this.BackgroundPicHeightPercent = new Long(source.BackgroundPicHeightPercent);
        }
        if (source.TextBoxXPositionPercent != null) {
            this.TextBoxXPositionPercent = new Long(source.TextBoxXPositionPercent);
        }
        if (source.TextBoxYPositionPercent != null) {
            this.TextBoxYPositionPercent = new Long(source.TextBoxYPositionPercent);
        }
        if (source.AudioTranslationVoiceType != null) {
            this.AudioTranslationVoiceType = new Long(source.AudioTranslationVoiceType);
        }
        if (source.AuditConfId != null) {
            this.AuditConfId = new Long(source.AuditConfId);
        }
        if (source.AudioTextBizType != null) {
            this.AudioTextBizType = new String(source.AudioTextBizType);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.SubtitleLangType != null) {
            this.SubtitleLangType = new String(source.SubtitleLangType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);
        this.setParamSimple(map, prefix + "TemplateName", this.TemplateName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Font", this.Font);
        this.setParamSimple(map, prefix + "FontColor", this.FontColor);
        this.setParamSimple(map, prefix + "DisplayBackgroundBox", this.DisplayBackgroundBox);
        this.setParamSimple(map, prefix + "XPositionPercent", this.XPositionPercent);
        this.setParamSimple(map, prefix + "YPositionPercent", this.YPositionPercent);
        this.setParamSimple(map, prefix + "MaxLines", this.MaxLines);
        this.setParamSimple(map, prefix + "MaxWordsPerLine", this.MaxWordsPerLine);
        this.setParamSimple(map, prefix + "PreviewContent", this.PreviewContent);
        this.setParamSimple(map, prefix + "PreviewWindowWidth", this.PreviewWindowWidth);
        this.setParamSimple(map, prefix + "PreviewWindowHeight", this.PreviewWindowHeight);
        this.setParamSimple(map, prefix + "BackgroundBoxColor", this.BackgroundBoxColor);
        this.setParamSimple(map, prefix + "BackgroundBoxAlpha", this.BackgroundBoxAlpha);
        this.setParamSimple(map, prefix + "SourceLanguage", this.SourceLanguage);
        this.setParamArraySimple(map, prefix + "TargetLanguage.", this.TargetLanguage);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "TranslateSubtitleFont", this.TranslateSubtitleFont);
        this.setParamSimple(map, prefix + "TranslateSubtitleFontColor", this.TranslateSubtitleFontColor);
        this.setParamSimple(map, prefix + "DisplayMode", this.DisplayMode);
        this.setParamSimple(map, prefix + "DelayTimeMS", this.DelayTimeMS);
        this.setParamSimple(map, prefix + "HotWordsConfID", this.HotWordsConfID);
        this.setParamSimple(map, prefix + "TermBaseConfID", this.TermBaseConfID);
        this.setParamSimple(map, prefix + "BackgroundType", this.BackgroundType);
        this.setParamSimple(map, prefix + "TextBoxWidthPercent", this.TextBoxWidthPercent);
        this.setParamSimple(map, prefix + "BackgroudPicURL", this.BackgroudPicURL);
        this.setParamSimple(map, prefix + "BackgroundPicXPositionPercent", this.BackgroundPicXPositionPercent);
        this.setParamSimple(map, prefix + "BackgroundPicYPositionPercent", this.BackgroundPicYPositionPercent);
        this.setParamSimple(map, prefix + "BackgroundPicWidthPercent", this.BackgroundPicWidthPercent);
        this.setParamSimple(map, prefix + "BackgroundPicHeightPercent", this.BackgroundPicHeightPercent);
        this.setParamSimple(map, prefix + "TextBoxXPositionPercent", this.TextBoxXPositionPercent);
        this.setParamSimple(map, prefix + "TextBoxYPositionPercent", this.TextBoxYPositionPercent);
        this.setParamSimple(map, prefix + "AudioTranslationVoiceType", this.AudioTranslationVoiceType);
        this.setParamSimple(map, prefix + "AuditConfId", this.AuditConfId);
        this.setParamSimple(map, prefix + "AudioTextBizType", this.AudioTextBizType);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "SubtitleLangType", this.SubtitleLangType);

    }
}

