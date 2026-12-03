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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SubtitleTemplate extends AbstractModel {

    /**
    * <p>要压制到视频中的字幕文件地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>指定要压制到视频中的字幕轨道，Streamindex的取值从0开始，0表示使用源视频中的第一条字幕轨。如果指定了Path，则优先使用Path。Path 和 StreamIndex 至少指定一个。</p><ul><li>注意：StreamIndex必须与源文件中的字幕轨索引一致。例如，源文件中的字幕轨为stream#0:3，则StreamIndex应为3，否则可能导致任务处理失败。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StreamIndex")
    @Expose
    private Long StreamIndex;

    /**
    * <p>要压制到视频中的字幕文件的输入信息，目前仅支持存储在COS的字幕文件</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubtitleFileInput")
    @Expose
    private MediaInputInfo SubtitleFileInput;

    /**
    * <p>压制字幕字体文件的输入信息，目前仅支持url和cos。都填时url优先于cos。填了FontFileInput时FontFileInput优先于FontType</p>
    */
    @SerializedName("FontFileInput")
    @Expose
    private MediaInputInfo FontFileInput;

    /**
    * <p>字体类型，支持：</p><li>hei.ttf：黑体</li><li>song.ttf：宋体</li><li>kai.ttf（推荐）或 simkai.ttf：楷体</li><li>msyh.ttf：微软雅黑</li><li>msyhbd.ttf：微软雅黑加粗</li><li>hkjgt.ttf：华康金刚体</li><li>dhttx.ttf：典黑体特细</li><li>xqgdzt.ttf：喜鹊古字典体</li><li>qpcyt.ttf：巧拼超圆体</li><li>arial.ttf：仅支持英文</li><li>dinalternate.ttf：DIN Alternate Bold</li><li>helveticalt.ttf：Helvetica</li><li>helveticains.ttf：Helvetica Inserat</li><li>trajanpro.ttf：TrajanPro-Bold</li><li>korean.ttf：韩语</li><li>japanese.ttf：日语</li><li>thai.ttf：泰语</li><li>roboto.ttf：Roboto</li><li>notosans.ttf：NotoSans</li><li>notosansthai.ttf：泰语NotoSansThai</li><li>sarabun.ttf：泰语Sarabun</li><li>kanit.ttf：泰语Kanit</li><li>charmonman.ttf：泰语Charmonman</li><li>notonaskharabic.ttf：阿拉伯语NotoNaskhArabic</li><li>notosansdevanagari.ttf：印度语NotoSansDevanagari</li><li>notosanstc.ttf：粤语思源黑体NotoSansTC</li><li>notosanskr.ttf：韩语NotoSansKR</li><li>gothica1.ttf：韩语GothicA1</li><li>nanummyeongjo.ttf：韩语NanumMyeongjo</li><li>notosansjp.ttf：日语NotoSansJP</li><li>notoserifjp.ttf：日语NotoSerifJP</li><li>shipporimincho.ttf：日语ShipporiMincho</li>默认：hei.ttf 黑体。<br>注意：<li>楷体推荐使用kai.ttf</li><li>填了FontFileInput时FontFileInput优先</li>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FontType")
    @Expose
    private String FontType;

    /**
    * <p>字体大小，不指定则以字幕文件中为准。支持像素和百分比格式：- 像素：Npx，N范围：(0,4096]。- 百分比：N%，N范围：(0,100]；例如10%表示字幕字体大小=10%*源视频高度。不填且字幕文件无设置时，默认源视频高度的5%。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FontSize")
    @Expose
    private String FontSize;

    /**
    * <p>字体颜色，格式：0xRRGGBB，默认值：0xFFFFFF（白色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FontColor")
    @Expose
    private String FontColor;

    /**
    * <p>文字透明度，取值范围：(0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：1。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FontAlpha")
    @Expose
    private Float FontAlpha;

    /**
    * <p>字幕y轴坐标位置，指定此参数会忽略字幕文件自带坐标；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕y坐标=10%<em>源视频高度。默认值：源视频高度</em>4%。注意：坐标轴原点在源视频中轴线底部，字幕基准点在字幕中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("YPos")
    @Expose
    private String YPos;

    /**
    * <p>字幕背景底板的y轴坐标位置；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕背景底板y坐标=10%*源视频高度。不传表示不开启字幕背景底板。注意：坐标轴原点位于源视频的中轴线底部，字幕背景底板的基准点在其中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BoardY")
    @Expose
    private String BoardY;

    /**
    * <p>底板的宽度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认源视频宽像素的90%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BoardWidth")
    @Expose
    private Long BoardWidth;

    /**
    * <p>底板的高度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认为源视频高像素的15%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BoardHeight")
    @Expose
    private Long BoardHeight;

    /**
    * <p>底板颜色。格式：0xRRGGBB，<br>默认值：0x000000（黑色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BoardColor")
    @Expose
    private String BoardColor;

    /**
    * <p>字幕背景板透明度，取值范围：[0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：0.8。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BoardAlpha")
    @Expose
    private Float BoardAlpha;

    /**
    * <p>描边宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认源视频高度的0.3%。</li></ul>
    */
    @SerializedName("OutlineWidth")
    @Expose
    private Float OutlineWidth;

    /**
    * <p>描边颜色。6位16进制RGB。不填默认黑色。</p>
    */
    @SerializedName("OutlineColor")
    @Expose
    private String OutlineColor;

    /**
    * <p>描边透明度。(0，1] 正浮点数。不填默认1，完全不透明</p>
    */
    @SerializedName("OutlineAlpha")
    @Expose
    private Float OutlineAlpha;

    /**
    * <p>阴影宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认无阴影。</li></ul>
    */
    @SerializedName("ShadowWidth")
    @Expose
    private Float ShadowWidth;

    /**
    * <p>阴影颜色。6位16进制RGB。不填默认黑色（有设置阴影的情况下）</p>
    */
    @SerializedName("ShadowColor")
    @Expose
    private String ShadowColor;

    /**
    * <p>阴影透明度。(0，1] 正浮点数。不填默认1，完全不透明（有设置阴影的情况下）</p>
    */
    @SerializedName("ShadowAlpha")
    @Expose
    private Float ShadowAlpha;

    /**
    * <p>行间距。正整数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。不填默认0。</li></ul>
    */
    @SerializedName("LineSpacing")
    @Expose
    private Long LineSpacing;

    /**
    * <p>对齐方式，取值：top: 顶部对齐，字幕顶部按位置固定，底部随行数变化。bottom: 底部对齐，字幕底部按位置固定，顶部随行数变化。不填默认底部对齐。</p>
    */
    @SerializedName("Alignment")
    @Expose
    private String Alignment;

    /**
    * <p>默认0。为1时BoardWidth代表百分之几，以视频宽为基准</p>
    */
    @SerializedName("BoardWidthUnit")
    @Expose
    private Long BoardWidthUnit;

    /**
    * <p>默认0。为1时BoardHeight代表百分之几，以视频高为基准</p>
    */
    @SerializedName("BoardHeightUnit")
    @Expose
    private Long BoardHeightUnit;

    /**
    * <p>默认0。为1时OutlineWidth代表百分之几，以视频高为基准</p>
    */
    @SerializedName("OutlineWidthUnit")
    @Expose
    private Long OutlineWidthUnit;

    /**
    * <p>默认0。为1时ShadowWidth代表百分之几，以视频高为基准</p>
    */
    @SerializedName("ShadowWidthUnit")
    @Expose
    private Long ShadowWidthUnit;

    /**
    * <p>默认0。为1时LineSpacing代表百分之几，以视频高为基准</p>
    */
    @SerializedName("LineSpacingUnit")
    @Expose
    private Long LineSpacingUnit;

    /**
     * Get <p>要压制到视频中的字幕文件地址。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Path <p>要压制到视频中的字幕文件地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>要压制到视频中的字幕文件地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Path <p>要压制到视频中的字幕文件地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>指定要压制到视频中的字幕轨道，Streamindex的取值从0开始，0表示使用源视频中的第一条字幕轨。如果指定了Path，则优先使用Path。Path 和 StreamIndex 至少指定一个。</p><ul><li>注意：StreamIndex必须与源文件中的字幕轨索引一致。例如，源文件中的字幕轨为stream#0:3，则StreamIndex应为3，否则可能导致任务处理失败。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StreamIndex <p>指定要压制到视频中的字幕轨道，Streamindex的取值从0开始，0表示使用源视频中的第一条字幕轨。如果指定了Path，则优先使用Path。Path 和 StreamIndex 至少指定一个。</p><ul><li>注意：StreamIndex必须与源文件中的字幕轨索引一致。例如，源文件中的字幕轨为stream#0:3，则StreamIndex应为3，否则可能导致任务处理失败。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getStreamIndex() {
        return this.StreamIndex;
    }

    /**
     * Set <p>指定要压制到视频中的字幕轨道，Streamindex的取值从0开始，0表示使用源视频中的第一条字幕轨。如果指定了Path，则优先使用Path。Path 和 StreamIndex 至少指定一个。</p><ul><li>注意：StreamIndex必须与源文件中的字幕轨索引一致。例如，源文件中的字幕轨为stream#0:3，则StreamIndex应为3，否则可能导致任务处理失败。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StreamIndex <p>指定要压制到视频中的字幕轨道，Streamindex的取值从0开始，0表示使用源视频中的第一条字幕轨。如果指定了Path，则优先使用Path。Path 和 StreamIndex 至少指定一个。</p><ul><li>注意：StreamIndex必须与源文件中的字幕轨索引一致。例如，源文件中的字幕轨为stream#0:3，则StreamIndex应为3，否则可能导致任务处理失败。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStreamIndex(Long StreamIndex) {
        this.StreamIndex = StreamIndex;
    }

    /**
     * Get <p>要压制到视频中的字幕文件的输入信息，目前仅支持存储在COS的字幕文件</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubtitleFileInput <p>要压制到视频中的字幕文件的输入信息，目前仅支持存储在COS的字幕文件</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MediaInputInfo getSubtitleFileInput() {
        return this.SubtitleFileInput;
    }

    /**
     * Set <p>要压制到视频中的字幕文件的输入信息，目前仅支持存储在COS的字幕文件</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubtitleFileInput <p>要压制到视频中的字幕文件的输入信息，目前仅支持存储在COS的字幕文件</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubtitleFileInput(MediaInputInfo SubtitleFileInput) {
        this.SubtitleFileInput = SubtitleFileInput;
    }

    /**
     * Get <p>压制字幕字体文件的输入信息，目前仅支持url和cos。都填时url优先于cos。填了FontFileInput时FontFileInput优先于FontType</p> 
     * @return FontFileInput <p>压制字幕字体文件的输入信息，目前仅支持url和cos。都填时url优先于cos。填了FontFileInput时FontFileInput优先于FontType</p>
     */
    public MediaInputInfo getFontFileInput() {
        return this.FontFileInput;
    }

    /**
     * Set <p>压制字幕字体文件的输入信息，目前仅支持url和cos。都填时url优先于cos。填了FontFileInput时FontFileInput优先于FontType</p>
     * @param FontFileInput <p>压制字幕字体文件的输入信息，目前仅支持url和cos。都填时url优先于cos。填了FontFileInput时FontFileInput优先于FontType</p>
     */
    public void setFontFileInput(MediaInputInfo FontFileInput) {
        this.FontFileInput = FontFileInput;
    }

    /**
     * Get <p>字体类型，支持：</p><li>hei.ttf：黑体</li><li>song.ttf：宋体</li><li>kai.ttf（推荐）或 simkai.ttf：楷体</li><li>msyh.ttf：微软雅黑</li><li>msyhbd.ttf：微软雅黑加粗</li><li>hkjgt.ttf：华康金刚体</li><li>dhttx.ttf：典黑体特细</li><li>xqgdzt.ttf：喜鹊古字典体</li><li>qpcyt.ttf：巧拼超圆体</li><li>arial.ttf：仅支持英文</li><li>dinalternate.ttf：DIN Alternate Bold</li><li>helveticalt.ttf：Helvetica</li><li>helveticains.ttf：Helvetica Inserat</li><li>trajanpro.ttf：TrajanPro-Bold</li><li>korean.ttf：韩语</li><li>japanese.ttf：日语</li><li>thai.ttf：泰语</li><li>roboto.ttf：Roboto</li><li>notosans.ttf：NotoSans</li><li>notosansthai.ttf：泰语NotoSansThai</li><li>sarabun.ttf：泰语Sarabun</li><li>kanit.ttf：泰语Kanit</li><li>charmonman.ttf：泰语Charmonman</li><li>notonaskharabic.ttf：阿拉伯语NotoNaskhArabic</li><li>notosansdevanagari.ttf：印度语NotoSansDevanagari</li><li>notosanstc.ttf：粤语思源黑体NotoSansTC</li><li>notosanskr.ttf：韩语NotoSansKR</li><li>gothica1.ttf：韩语GothicA1</li><li>nanummyeongjo.ttf：韩语NanumMyeongjo</li><li>notosansjp.ttf：日语NotoSansJP</li><li>notoserifjp.ttf：日语NotoSerifJP</li><li>shipporimincho.ttf：日语ShipporiMincho</li>默认：hei.ttf 黑体。<br>注意：<li>楷体推荐使用kai.ttf</li><li>填了FontFileInput时FontFileInput优先</li>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FontType <p>字体类型，支持：</p><li>hei.ttf：黑体</li><li>song.ttf：宋体</li><li>kai.ttf（推荐）或 simkai.ttf：楷体</li><li>msyh.ttf：微软雅黑</li><li>msyhbd.ttf：微软雅黑加粗</li><li>hkjgt.ttf：华康金刚体</li><li>dhttx.ttf：典黑体特细</li><li>xqgdzt.ttf：喜鹊古字典体</li><li>qpcyt.ttf：巧拼超圆体</li><li>arial.ttf：仅支持英文</li><li>dinalternate.ttf：DIN Alternate Bold</li><li>helveticalt.ttf：Helvetica</li><li>helveticains.ttf：Helvetica Inserat</li><li>trajanpro.ttf：TrajanPro-Bold</li><li>korean.ttf：韩语</li><li>japanese.ttf：日语</li><li>thai.ttf：泰语</li><li>roboto.ttf：Roboto</li><li>notosans.ttf：NotoSans</li><li>notosansthai.ttf：泰语NotoSansThai</li><li>sarabun.ttf：泰语Sarabun</li><li>kanit.ttf：泰语Kanit</li><li>charmonman.ttf：泰语Charmonman</li><li>notonaskharabic.ttf：阿拉伯语NotoNaskhArabic</li><li>notosansdevanagari.ttf：印度语NotoSansDevanagari</li><li>notosanstc.ttf：粤语思源黑体NotoSansTC</li><li>notosanskr.ttf：韩语NotoSansKR</li><li>gothica1.ttf：韩语GothicA1</li><li>nanummyeongjo.ttf：韩语NanumMyeongjo</li><li>notosansjp.ttf：日语NotoSansJP</li><li>notoserifjp.ttf：日语NotoSerifJP</li><li>shipporimincho.ttf：日语ShipporiMincho</li>默认：hei.ttf 黑体。<br>注意：<li>楷体推荐使用kai.ttf</li><li>填了FontFileInput时FontFileInput优先</li>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFontType() {
        return this.FontType;
    }

    /**
     * Set <p>字体类型，支持：</p><li>hei.ttf：黑体</li><li>song.ttf：宋体</li><li>kai.ttf（推荐）或 simkai.ttf：楷体</li><li>msyh.ttf：微软雅黑</li><li>msyhbd.ttf：微软雅黑加粗</li><li>hkjgt.ttf：华康金刚体</li><li>dhttx.ttf：典黑体特细</li><li>xqgdzt.ttf：喜鹊古字典体</li><li>qpcyt.ttf：巧拼超圆体</li><li>arial.ttf：仅支持英文</li><li>dinalternate.ttf：DIN Alternate Bold</li><li>helveticalt.ttf：Helvetica</li><li>helveticains.ttf：Helvetica Inserat</li><li>trajanpro.ttf：TrajanPro-Bold</li><li>korean.ttf：韩语</li><li>japanese.ttf：日语</li><li>thai.ttf：泰语</li><li>roboto.ttf：Roboto</li><li>notosans.ttf：NotoSans</li><li>notosansthai.ttf：泰语NotoSansThai</li><li>sarabun.ttf：泰语Sarabun</li><li>kanit.ttf：泰语Kanit</li><li>charmonman.ttf：泰语Charmonman</li><li>notonaskharabic.ttf：阿拉伯语NotoNaskhArabic</li><li>notosansdevanagari.ttf：印度语NotoSansDevanagari</li><li>notosanstc.ttf：粤语思源黑体NotoSansTC</li><li>notosanskr.ttf：韩语NotoSansKR</li><li>gothica1.ttf：韩语GothicA1</li><li>nanummyeongjo.ttf：韩语NanumMyeongjo</li><li>notosansjp.ttf：日语NotoSansJP</li><li>notoserifjp.ttf：日语NotoSerifJP</li><li>shipporimincho.ttf：日语ShipporiMincho</li>默认：hei.ttf 黑体。<br>注意：<li>楷体推荐使用kai.ttf</li><li>填了FontFileInput时FontFileInput优先</li>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FontType <p>字体类型，支持：</p><li>hei.ttf：黑体</li><li>song.ttf：宋体</li><li>kai.ttf（推荐）或 simkai.ttf：楷体</li><li>msyh.ttf：微软雅黑</li><li>msyhbd.ttf：微软雅黑加粗</li><li>hkjgt.ttf：华康金刚体</li><li>dhttx.ttf：典黑体特细</li><li>xqgdzt.ttf：喜鹊古字典体</li><li>qpcyt.ttf：巧拼超圆体</li><li>arial.ttf：仅支持英文</li><li>dinalternate.ttf：DIN Alternate Bold</li><li>helveticalt.ttf：Helvetica</li><li>helveticains.ttf：Helvetica Inserat</li><li>trajanpro.ttf：TrajanPro-Bold</li><li>korean.ttf：韩语</li><li>japanese.ttf：日语</li><li>thai.ttf：泰语</li><li>roboto.ttf：Roboto</li><li>notosans.ttf：NotoSans</li><li>notosansthai.ttf：泰语NotoSansThai</li><li>sarabun.ttf：泰语Sarabun</li><li>kanit.ttf：泰语Kanit</li><li>charmonman.ttf：泰语Charmonman</li><li>notonaskharabic.ttf：阿拉伯语NotoNaskhArabic</li><li>notosansdevanagari.ttf：印度语NotoSansDevanagari</li><li>notosanstc.ttf：粤语思源黑体NotoSansTC</li><li>notosanskr.ttf：韩语NotoSansKR</li><li>gothica1.ttf：韩语GothicA1</li><li>nanummyeongjo.ttf：韩语NanumMyeongjo</li><li>notosansjp.ttf：日语NotoSansJP</li><li>notoserifjp.ttf：日语NotoSerifJP</li><li>shipporimincho.ttf：日语ShipporiMincho</li>默认：hei.ttf 黑体。<br>注意：<li>楷体推荐使用kai.ttf</li><li>填了FontFileInput时FontFileInput优先</li>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFontType(String FontType) {
        this.FontType = FontType;
    }

    /**
     * Get <p>字体大小，不指定则以字幕文件中为准。支持像素和百分比格式：- 像素：Npx，N范围：(0,4096]。- 百分比：N%，N范围：(0,100]；例如10%表示字幕字体大小=10%*源视频高度。不填且字幕文件无设置时，默认源视频高度的5%。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FontSize <p>字体大小，不指定则以字幕文件中为准。支持像素和百分比格式：- 像素：Npx，N范围：(0,4096]。- 百分比：N%，N范围：(0,100]；例如10%表示字幕字体大小=10%*源视频高度。不填且字幕文件无设置时，默认源视频高度的5%。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFontSize() {
        return this.FontSize;
    }

    /**
     * Set <p>字体大小，不指定则以字幕文件中为准。支持像素和百分比格式：- 像素：Npx，N范围：(0,4096]。- 百分比：N%，N范围：(0,100]；例如10%表示字幕字体大小=10%*源视频高度。不填且字幕文件无设置时，默认源视频高度的5%。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FontSize <p>字体大小，不指定则以字幕文件中为准。支持像素和百分比格式：- 像素：Npx，N范围：(0,4096]。- 百分比：N%，N范围：(0,100]；例如10%表示字幕字体大小=10%*源视频高度。不填且字幕文件无设置时，默认源视频高度的5%。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFontSize(String FontSize) {
        this.FontSize = FontSize;
    }

    /**
     * Get <p>字体颜色，格式：0xRRGGBB，默认值：0xFFFFFF（白色）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FontColor <p>字体颜色，格式：0xRRGGBB，默认值：0xFFFFFF（白色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFontColor() {
        return this.FontColor;
    }

    /**
     * Set <p>字体颜色，格式：0xRRGGBB，默认值：0xFFFFFF（白色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FontColor <p>字体颜色，格式：0xRRGGBB，默认值：0xFFFFFF（白色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFontColor(String FontColor) {
        this.FontColor = FontColor;
    }

    /**
     * Get <p>文字透明度，取值范围：(0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：1。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FontAlpha <p>文字透明度，取值范围：(0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：1。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getFontAlpha() {
        return this.FontAlpha;
    }

    /**
     * Set <p>文字透明度，取值范围：(0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：1。
注意：此字段可能返回 null，表示取不到有效值。
     * @param FontAlpha <p>文字透明度，取值范围：(0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：1。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFontAlpha(Float FontAlpha) {
        this.FontAlpha = FontAlpha;
    }

    /**
     * Get <p>字幕y轴坐标位置，指定此参数会忽略字幕文件自带坐标；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕y坐标=10%<em>源视频高度。默认值：源视频高度</em>4%。注意：坐标轴原点在源视频中轴线底部，字幕基准点在字幕中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return YPos <p>字幕y轴坐标位置，指定此参数会忽略字幕文件自带坐标；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕y坐标=10%<em>源视频高度。默认值：源视频高度</em>4%。注意：坐标轴原点在源视频中轴线底部，字幕基准点在字幕中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getYPos() {
        return this.YPos;
    }

    /**
     * Set <p>字幕y轴坐标位置，指定此参数会忽略字幕文件自带坐标；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕y坐标=10%<em>源视频高度。默认值：源视频高度</em>4%。注意：坐标轴原点在源视频中轴线底部，字幕基准点在字幕中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param YPos <p>字幕y轴坐标位置，指定此参数会忽略字幕文件自带坐标；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕y坐标=10%<em>源视频高度。默认值：源视频高度</em>4%。注意：坐标轴原点在源视频中轴线底部，字幕基准点在字幕中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setYPos(String YPos) {
        this.YPos = YPos;
    }

    /**
     * Get <p>字幕背景底板的y轴坐标位置；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕背景底板y坐标=10%*源视频高度。不传表示不开启字幕背景底板。注意：坐标轴原点位于源视频的中轴线底部，字幕背景底板的基准点在其中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BoardY <p>字幕背景底板的y轴坐标位置；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕背景底板y坐标=10%*源视频高度。不传表示不开启字幕背景底板。注意：坐标轴原点位于源视频的中轴线底部，字幕背景底板的基准点在其中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBoardY() {
        return this.BoardY;
    }

    /**
     * Set <p>字幕背景底板的y轴坐标位置；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕背景底板y坐标=10%*源视频高度。不传表示不开启字幕背景底板。注意：坐标轴原点位于源视频的中轴线底部，字幕背景底板的基准点在其中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BoardY <p>字幕背景底板的y轴坐标位置；支持像素和百分比格式：- 像素：Npx，N范围：[0,4096]。- 百分比：N%，N范围：[0,100]；例如10%表示字幕背景底板y坐标=10%*源视频高度。不传表示不开启字幕背景底板。注意：坐标轴原点位于源视频的中轴线底部，字幕背景底板的基准点在其中轴线底部，参考下图：<img src="https://ie-mps-1258344699.cos.ap-nanjing.tencentcos.cn/common/cloud/mps-demo/102_ai_subtitle/subtitle_style.png" alt="image"></p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBoardY(String BoardY) {
        this.BoardY = BoardY;
    }

    /**
     * Get <p>底板的宽度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认源视频宽像素的90%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BoardWidth <p>底板的宽度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认源视频宽像素的90%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBoardWidth() {
        return this.BoardWidth;
    }

    /**
     * Set <p>底板的宽度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认源视频宽像素的90%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BoardWidth <p>底板的宽度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认源视频宽像素的90%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBoardWidth(Long BoardWidth) {
        this.BoardWidth = BoardWidth;
    }

    /**
     * Get <p>底板的高度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认为源视频高像素的15%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BoardHeight <p>底板的高度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认为源视频高像素的15%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBoardHeight() {
        return this.BoardHeight;
    }

    /**
     * Set <p>底板的高度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认为源视频高像素的15%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BoardHeight <p>底板的高度，正整数。</p><ul><li>代表像素时，取值范围：[0,4096]。</li><li>代表百分数时，[0, 100]。<br>开启底板且不填此值时，默认为源视频高像素的15%。</li></ul>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBoardHeight(Long BoardHeight) {
        this.BoardHeight = BoardHeight;
    }

    /**
     * Get <p>底板颜色。格式：0xRRGGBB，<br>默认值：0x000000（黑色）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BoardColor <p>底板颜色。格式：0xRRGGBB，<br>默认值：0x000000（黑色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBoardColor() {
        return this.BoardColor;
    }

    /**
     * Set <p>底板颜色。格式：0xRRGGBB，<br>默认值：0x000000（黑色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BoardColor <p>底板颜色。格式：0xRRGGBB，<br>默认值：0x000000（黑色）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBoardColor(String BoardColor) {
        this.BoardColor = BoardColor;
    }

    /**
     * Get <p>字幕背景板透明度，取值范围：[0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：0.8。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BoardAlpha <p>字幕背景板透明度，取值范围：[0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：0.8。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getBoardAlpha() {
        return this.BoardAlpha;
    }

    /**
     * Set <p>字幕背景板透明度，取值范围：[0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：0.8。
注意：此字段可能返回 null，表示取不到有效值。
     * @param BoardAlpha <p>字幕背景板透明度，取值范围：[0, 1]</p><li>0：完全透明</li><li>1：完全不透明</li>默认值：0.8。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBoardAlpha(Float BoardAlpha) {
        this.BoardAlpha = BoardAlpha;
    }

    /**
     * Get <p>描边宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认源视频高度的0.3%。</li></ul> 
     * @return OutlineWidth <p>描边宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认源视频高度的0.3%。</li></ul>
     */
    public Float getOutlineWidth() {
        return this.OutlineWidth;
    }

    /**
     * Set <p>描边宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认源视频高度的0.3%。</li></ul>
     * @param OutlineWidth <p>描边宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认源视频高度的0.3%。</li></ul>
     */
    public void setOutlineWidth(Float OutlineWidth) {
        this.OutlineWidth = OutlineWidth;
    }

    /**
     * Get <p>描边颜色。6位16进制RGB。不填默认黑色。</p> 
     * @return OutlineColor <p>描边颜色。6位16进制RGB。不填默认黑色。</p>
     */
    public String getOutlineColor() {
        return this.OutlineColor;
    }

    /**
     * Set <p>描边颜色。6位16进制RGB。不填默认黑色。</p>
     * @param OutlineColor <p>描边颜色。6位16进制RGB。不填默认黑色。</p>
     */
    public void setOutlineColor(String OutlineColor) {
        this.OutlineColor = OutlineColor;
    }

    /**
     * Get <p>描边透明度。(0，1] 正浮点数。不填默认1，完全不透明</p> 
     * @return OutlineAlpha <p>描边透明度。(0，1] 正浮点数。不填默认1，完全不透明</p>
     */
    public Float getOutlineAlpha() {
        return this.OutlineAlpha;
    }

    /**
     * Set <p>描边透明度。(0，1] 正浮点数。不填默认1，完全不透明</p>
     * @param OutlineAlpha <p>描边透明度。(0，1] 正浮点数。不填默认1，完全不透明</p>
     */
    public void setOutlineAlpha(Float OutlineAlpha) {
        this.OutlineAlpha = OutlineAlpha;
    }

    /**
     * Get <p>阴影宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认无阴影。</li></ul> 
     * @return ShadowWidth <p>阴影宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认无阴影。</li></ul>
     */
    public Float getShadowWidth() {
        return this.ShadowWidth;
    }

    /**
     * Set <p>阴影宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认无阴影。</li></ul>
     * @param ShadowWidth <p>阴影宽度。浮点数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。<br>不填默认无阴影。</li></ul>
     */
    public void setShadowWidth(Float ShadowWidth) {
        this.ShadowWidth = ShadowWidth;
    }

    /**
     * Get <p>阴影颜色。6位16进制RGB。不填默认黑色（有设置阴影的情况下）</p> 
     * @return ShadowColor <p>阴影颜色。6位16进制RGB。不填默认黑色（有设置阴影的情况下）</p>
     */
    public String getShadowColor() {
        return this.ShadowColor;
    }

    /**
     * Set <p>阴影颜色。6位16进制RGB。不填默认黑色（有设置阴影的情况下）</p>
     * @param ShadowColor <p>阴影颜色。6位16进制RGB。不填默认黑色（有设置阴影的情况下）</p>
     */
    public void setShadowColor(String ShadowColor) {
        this.ShadowColor = ShadowColor;
    }

    /**
     * Get <p>阴影透明度。(0，1] 正浮点数。不填默认1，完全不透明（有设置阴影的情况下）</p> 
     * @return ShadowAlpha <p>阴影透明度。(0，1] 正浮点数。不填默认1，完全不透明（有设置阴影的情况下）</p>
     */
    public Float getShadowAlpha() {
        return this.ShadowAlpha;
    }

    /**
     * Set <p>阴影透明度。(0，1] 正浮点数。不填默认1，完全不透明（有设置阴影的情况下）</p>
     * @param ShadowAlpha <p>阴影透明度。(0，1] 正浮点数。不填默认1，完全不透明（有设置阴影的情况下）</p>
     */
    public void setShadowAlpha(Float ShadowAlpha) {
        this.ShadowAlpha = ShadowAlpha;
    }

    /**
     * Get <p>行间距。正整数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。不填默认0。</li></ul> 
     * @return LineSpacing <p>行间距。正整数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。不填默认0。</li></ul>
     */
    public Long getLineSpacing() {
        return this.LineSpacing;
    }

    /**
     * Set <p>行间距。正整数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。不填默认0。</li></ul>
     * @param LineSpacing <p>行间距。正整数。</p><ul><li>代表像素值时， [0, 1000]。</li><li>代表百分数时，[0, 100]。不填默认0。</li></ul>
     */
    public void setLineSpacing(Long LineSpacing) {
        this.LineSpacing = LineSpacing;
    }

    /**
     * Get <p>对齐方式，取值：top: 顶部对齐，字幕顶部按位置固定，底部随行数变化。bottom: 底部对齐，字幕底部按位置固定，顶部随行数变化。不填默认底部对齐。</p> 
     * @return Alignment <p>对齐方式，取值：top: 顶部对齐，字幕顶部按位置固定，底部随行数变化。bottom: 底部对齐，字幕底部按位置固定，顶部随行数变化。不填默认底部对齐。</p>
     */
    public String getAlignment() {
        return this.Alignment;
    }

    /**
     * Set <p>对齐方式，取值：top: 顶部对齐，字幕顶部按位置固定，底部随行数变化。bottom: 底部对齐，字幕底部按位置固定，顶部随行数变化。不填默认底部对齐。</p>
     * @param Alignment <p>对齐方式，取值：top: 顶部对齐，字幕顶部按位置固定，底部随行数变化。bottom: 底部对齐，字幕底部按位置固定，顶部随行数变化。不填默认底部对齐。</p>
     */
    public void setAlignment(String Alignment) {
        this.Alignment = Alignment;
    }

    /**
     * Get <p>默认0。为1时BoardWidth代表百分之几，以视频宽为基准</p> 
     * @return BoardWidthUnit <p>默认0。为1时BoardWidth代表百分之几，以视频宽为基准</p>
     */
    public Long getBoardWidthUnit() {
        return this.BoardWidthUnit;
    }

    /**
     * Set <p>默认0。为1时BoardWidth代表百分之几，以视频宽为基准</p>
     * @param BoardWidthUnit <p>默认0。为1时BoardWidth代表百分之几，以视频宽为基准</p>
     */
    public void setBoardWidthUnit(Long BoardWidthUnit) {
        this.BoardWidthUnit = BoardWidthUnit;
    }

    /**
     * Get <p>默认0。为1时BoardHeight代表百分之几，以视频高为基准</p> 
     * @return BoardHeightUnit <p>默认0。为1时BoardHeight代表百分之几，以视频高为基准</p>
     */
    public Long getBoardHeightUnit() {
        return this.BoardHeightUnit;
    }

    /**
     * Set <p>默认0。为1时BoardHeight代表百分之几，以视频高为基准</p>
     * @param BoardHeightUnit <p>默认0。为1时BoardHeight代表百分之几，以视频高为基准</p>
     */
    public void setBoardHeightUnit(Long BoardHeightUnit) {
        this.BoardHeightUnit = BoardHeightUnit;
    }

    /**
     * Get <p>默认0。为1时OutlineWidth代表百分之几，以视频高为基准</p> 
     * @return OutlineWidthUnit <p>默认0。为1时OutlineWidth代表百分之几，以视频高为基准</p>
     */
    public Long getOutlineWidthUnit() {
        return this.OutlineWidthUnit;
    }

    /**
     * Set <p>默认0。为1时OutlineWidth代表百分之几，以视频高为基准</p>
     * @param OutlineWidthUnit <p>默认0。为1时OutlineWidth代表百分之几，以视频高为基准</p>
     */
    public void setOutlineWidthUnit(Long OutlineWidthUnit) {
        this.OutlineWidthUnit = OutlineWidthUnit;
    }

    /**
     * Get <p>默认0。为1时ShadowWidth代表百分之几，以视频高为基准</p> 
     * @return ShadowWidthUnit <p>默认0。为1时ShadowWidth代表百分之几，以视频高为基准</p>
     */
    public Long getShadowWidthUnit() {
        return this.ShadowWidthUnit;
    }

    /**
     * Set <p>默认0。为1时ShadowWidth代表百分之几，以视频高为基准</p>
     * @param ShadowWidthUnit <p>默认0。为1时ShadowWidth代表百分之几，以视频高为基准</p>
     */
    public void setShadowWidthUnit(Long ShadowWidthUnit) {
        this.ShadowWidthUnit = ShadowWidthUnit;
    }

    /**
     * Get <p>默认0。为1时LineSpacing代表百分之几，以视频高为基准</p> 
     * @return LineSpacingUnit <p>默认0。为1时LineSpacing代表百分之几，以视频高为基准</p>
     */
    public Long getLineSpacingUnit() {
        return this.LineSpacingUnit;
    }

    /**
     * Set <p>默认0。为1时LineSpacing代表百分之几，以视频高为基准</p>
     * @param LineSpacingUnit <p>默认0。为1时LineSpacing代表百分之几，以视频高为基准</p>
     */
    public void setLineSpacingUnit(Long LineSpacingUnit) {
        this.LineSpacingUnit = LineSpacingUnit;
    }

    public SubtitleTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubtitleTemplate(SubtitleTemplate source) {
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.StreamIndex != null) {
            this.StreamIndex = new Long(source.StreamIndex);
        }
        if (source.SubtitleFileInput != null) {
            this.SubtitleFileInput = new MediaInputInfo(source.SubtitleFileInput);
        }
        if (source.FontFileInput != null) {
            this.FontFileInput = new MediaInputInfo(source.FontFileInput);
        }
        if (source.FontType != null) {
            this.FontType = new String(source.FontType);
        }
        if (source.FontSize != null) {
            this.FontSize = new String(source.FontSize);
        }
        if (source.FontColor != null) {
            this.FontColor = new String(source.FontColor);
        }
        if (source.FontAlpha != null) {
            this.FontAlpha = new Float(source.FontAlpha);
        }
        if (source.YPos != null) {
            this.YPos = new String(source.YPos);
        }
        if (source.BoardY != null) {
            this.BoardY = new String(source.BoardY);
        }
        if (source.BoardWidth != null) {
            this.BoardWidth = new Long(source.BoardWidth);
        }
        if (source.BoardHeight != null) {
            this.BoardHeight = new Long(source.BoardHeight);
        }
        if (source.BoardColor != null) {
            this.BoardColor = new String(source.BoardColor);
        }
        if (source.BoardAlpha != null) {
            this.BoardAlpha = new Float(source.BoardAlpha);
        }
        if (source.OutlineWidth != null) {
            this.OutlineWidth = new Float(source.OutlineWidth);
        }
        if (source.OutlineColor != null) {
            this.OutlineColor = new String(source.OutlineColor);
        }
        if (source.OutlineAlpha != null) {
            this.OutlineAlpha = new Float(source.OutlineAlpha);
        }
        if (source.ShadowWidth != null) {
            this.ShadowWidth = new Float(source.ShadowWidth);
        }
        if (source.ShadowColor != null) {
            this.ShadowColor = new String(source.ShadowColor);
        }
        if (source.ShadowAlpha != null) {
            this.ShadowAlpha = new Float(source.ShadowAlpha);
        }
        if (source.LineSpacing != null) {
            this.LineSpacing = new Long(source.LineSpacing);
        }
        if (source.Alignment != null) {
            this.Alignment = new String(source.Alignment);
        }
        if (source.BoardWidthUnit != null) {
            this.BoardWidthUnit = new Long(source.BoardWidthUnit);
        }
        if (source.BoardHeightUnit != null) {
            this.BoardHeightUnit = new Long(source.BoardHeightUnit);
        }
        if (source.OutlineWidthUnit != null) {
            this.OutlineWidthUnit = new Long(source.OutlineWidthUnit);
        }
        if (source.ShadowWidthUnit != null) {
            this.ShadowWidthUnit = new Long(source.ShadowWidthUnit);
        }
        if (source.LineSpacingUnit != null) {
            this.LineSpacingUnit = new Long(source.LineSpacingUnit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "StreamIndex", this.StreamIndex);
        this.setParamObj(map, prefix + "SubtitleFileInput.", this.SubtitleFileInput);
        this.setParamObj(map, prefix + "FontFileInput.", this.FontFileInput);
        this.setParamSimple(map, prefix + "FontType", this.FontType);
        this.setParamSimple(map, prefix + "FontSize", this.FontSize);
        this.setParamSimple(map, prefix + "FontColor", this.FontColor);
        this.setParamSimple(map, prefix + "FontAlpha", this.FontAlpha);
        this.setParamSimple(map, prefix + "YPos", this.YPos);
        this.setParamSimple(map, prefix + "BoardY", this.BoardY);
        this.setParamSimple(map, prefix + "BoardWidth", this.BoardWidth);
        this.setParamSimple(map, prefix + "BoardHeight", this.BoardHeight);
        this.setParamSimple(map, prefix + "BoardColor", this.BoardColor);
        this.setParamSimple(map, prefix + "BoardAlpha", this.BoardAlpha);
        this.setParamSimple(map, prefix + "OutlineWidth", this.OutlineWidth);
        this.setParamSimple(map, prefix + "OutlineColor", this.OutlineColor);
        this.setParamSimple(map, prefix + "OutlineAlpha", this.OutlineAlpha);
        this.setParamSimple(map, prefix + "ShadowWidth", this.ShadowWidth);
        this.setParamSimple(map, prefix + "ShadowColor", this.ShadowColor);
        this.setParamSimple(map, prefix + "ShadowAlpha", this.ShadowAlpha);
        this.setParamSimple(map, prefix + "LineSpacing", this.LineSpacing);
        this.setParamSimple(map, prefix + "Alignment", this.Alignment);
        this.setParamSimple(map, prefix + "BoardWidthUnit", this.BoardWidthUnit);
        this.setParamSimple(map, prefix + "BoardHeightUnit", this.BoardHeightUnit);
        this.setParamSimple(map, prefix + "OutlineWidthUnit", this.OutlineWidthUnit);
        this.setParamSimple(map, prefix + "ShadowWidthUnit", this.ShadowWidthUnit);
        this.setParamSimple(map, prefix + "LineSpacingUnit", this.LineSpacingUnit);

    }
}

