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

public class AdaptiveDynamicStreamingTemplate extends AbstractModel {

    /**
    * <p>转自适应码流模板唯一标识。</p>
    */
    @SerializedName("Definition")
    @Expose
    private Long Definition;

    /**
    * <p>模板类型，取值范围：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>转自适应码流模板名称。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>转自适应码流模板描述信息。</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>转自适应码流格式，取值范围：</p><li>HLS，</li><li>MPEG-DASH。</li>
    */
    @SerializedName("Format")
    @Expose
    private String Format;

    /**
    * <p>转自适应码流输入流参数信息，最多输入10路流。</p>
    */
    @SerializedName("StreamInfos")
    @Expose
    private AdaptiveStreamTemplate [] StreamInfos;

    /**
    * <p>是否禁止视频低码率转高码率，取值范围：</p><li>0：否，</li><li>1：是。</li>
    */
    @SerializedName("DisableHigherVideoBitrate")
    @Expose
    private Long DisableHigherVideoBitrate;

    /**
    * <p>是否禁止视频分辨率转高分辨率，取值范围：</p><li>0：否，</li><li>1：是。</li>
    */
    @SerializedName("DisableHigherVideoResolution")
    @Expose
    private Long DisableHigherVideoResolution;

    /**
    * <p>模板创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>模板最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>是否为纯音频，0表示视频，1表示纯音频</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PureAudio")
    @Expose
    private Long PureAudio;

    /**
    * <p>分片类型，可选值：</p><li>ts-segment：HLS+TS 切片</li><li>ts-byterange：HLS+TS byte range</li><li>mp4-segment：HLS+MP4 切片</li><li>mp4-byterange：HLS/DASH+MP4 byte range</li><li>ts-packed-audio：TS+Packed Audio</li><li>mp4-packed-audio：MP4+Packed Audio</li>DASH格式下SegmentType只能为mp4-byterange<p>默认值：ts-segment<br>注：自适应码流的hls分片格式以此字段为准</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SegmentType")
    @Expose
    private String SegmentType;

    /**
     * Get <p>转自适应码流模板唯一标识。</p> 
     * @return Definition <p>转自适应码流模板唯一标识。</p>
     */
    public Long getDefinition() {
        return this.Definition;
    }

    /**
     * Set <p>转自适应码流模板唯一标识。</p>
     * @param Definition <p>转自适应码流模板唯一标识。</p>
     */
    public void setDefinition(Long Definition) {
        this.Definition = Definition;
    }

    /**
     * Get <p>模板类型，取值范围：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li> 
     * @return Type <p>模板类型，取值范围：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>模板类型，取值范围：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     * @param Type <p>模板类型，取值范围：</p><li>Preset：系统预置模板；</li><li>Custom：用户自定义模板。</li>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>转自适应码流模板名称。</p> 
     * @return Name <p>转自适应码流模板名称。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>转自适应码流模板名称。</p>
     * @param Name <p>转自适应码流模板名称。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>转自适应码流模板描述信息。</p> 
     * @return Comment <p>转自适应码流模板描述信息。</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>转自适应码流模板描述信息。</p>
     * @param Comment <p>转自适应码流模板描述信息。</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>转自适应码流格式，取值范围：</p><li>HLS，</li><li>MPEG-DASH。</li> 
     * @return Format <p>转自适应码流格式，取值范围：</p><li>HLS，</li><li>MPEG-DASH。</li>
     */
    public String getFormat() {
        return this.Format;
    }

    /**
     * Set <p>转自适应码流格式，取值范围：</p><li>HLS，</li><li>MPEG-DASH。</li>
     * @param Format <p>转自适应码流格式，取值范围：</p><li>HLS，</li><li>MPEG-DASH。</li>
     */
    public void setFormat(String Format) {
        this.Format = Format;
    }

    /**
     * Get <p>转自适应码流输入流参数信息，最多输入10路流。</p> 
     * @return StreamInfos <p>转自适应码流输入流参数信息，最多输入10路流。</p>
     */
    public AdaptiveStreamTemplate [] getStreamInfos() {
        return this.StreamInfos;
    }

    /**
     * Set <p>转自适应码流输入流参数信息，最多输入10路流。</p>
     * @param StreamInfos <p>转自适应码流输入流参数信息，最多输入10路流。</p>
     */
    public void setStreamInfos(AdaptiveStreamTemplate [] StreamInfos) {
        this.StreamInfos = StreamInfos;
    }

    /**
     * Get <p>是否禁止视频低码率转高码率，取值范围：</p><li>0：否，</li><li>1：是。</li> 
     * @return DisableHigherVideoBitrate <p>是否禁止视频低码率转高码率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     */
    public Long getDisableHigherVideoBitrate() {
        return this.DisableHigherVideoBitrate;
    }

    /**
     * Set <p>是否禁止视频低码率转高码率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     * @param DisableHigherVideoBitrate <p>是否禁止视频低码率转高码率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     */
    public void setDisableHigherVideoBitrate(Long DisableHigherVideoBitrate) {
        this.DisableHigherVideoBitrate = DisableHigherVideoBitrate;
    }

    /**
     * Get <p>是否禁止视频分辨率转高分辨率，取值范围：</p><li>0：否，</li><li>1：是。</li> 
     * @return DisableHigherVideoResolution <p>是否禁止视频分辨率转高分辨率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     */
    public Long getDisableHigherVideoResolution() {
        return this.DisableHigherVideoResolution;
    }

    /**
     * Set <p>是否禁止视频分辨率转高分辨率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     * @param DisableHigherVideoResolution <p>是否禁止视频分辨率转高分辨率，取值范围：</p><li>0：否，</li><li>1：是。</li>
     */
    public void setDisableHigherVideoResolution(Long DisableHigherVideoResolution) {
        this.DisableHigherVideoResolution = DisableHigherVideoResolution;
    }

    /**
     * Get <p>模板创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p> 
     * @return CreateTime <p>模板创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>模板创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     * @param CreateTime <p>模板创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>模板最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p> 
     * @return UpdateTime <p>模板最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>模板最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     * @param UpdateTime <p>模板最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>是否为纯音频，0表示视频，1表示纯音频</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PureAudio <p>是否为纯音频，0表示视频，1表示纯音频</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPureAudio() {
        return this.PureAudio;
    }

    /**
     * Set <p>是否为纯音频，0表示视频，1表示纯音频</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PureAudio <p>是否为纯音频，0表示视频，1表示纯音频</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPureAudio(Long PureAudio) {
        this.PureAudio = PureAudio;
    }

    /**
     * Get <p>分片类型，可选值：</p><li>ts-segment：HLS+TS 切片</li><li>ts-byterange：HLS+TS byte range</li><li>mp4-segment：HLS+MP4 切片</li><li>mp4-byterange：HLS/DASH+MP4 byte range</li><li>ts-packed-audio：TS+Packed Audio</li><li>mp4-packed-audio：MP4+Packed Audio</li>DASH格式下SegmentType只能为mp4-byterange<p>默认值：ts-segment<br>注：自适应码流的hls分片格式以此字段为准</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SegmentType <p>分片类型，可选值：</p><li>ts-segment：HLS+TS 切片</li><li>ts-byterange：HLS+TS byte range</li><li>mp4-segment：HLS+MP4 切片</li><li>mp4-byterange：HLS/DASH+MP4 byte range</li><li>ts-packed-audio：TS+Packed Audio</li><li>mp4-packed-audio：MP4+Packed Audio</li>DASH格式下SegmentType只能为mp4-byterange<p>默认值：ts-segment<br>注：自适应码流的hls分片格式以此字段为准</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSegmentType() {
        return this.SegmentType;
    }

    /**
     * Set <p>分片类型，可选值：</p><li>ts-segment：HLS+TS 切片</li><li>ts-byterange：HLS+TS byte range</li><li>mp4-segment：HLS+MP4 切片</li><li>mp4-byterange：HLS/DASH+MP4 byte range</li><li>ts-packed-audio：TS+Packed Audio</li><li>mp4-packed-audio：MP4+Packed Audio</li>DASH格式下SegmentType只能为mp4-byterange<p>默认值：ts-segment<br>注：自适应码流的hls分片格式以此字段为准</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SegmentType <p>分片类型，可选值：</p><li>ts-segment：HLS+TS 切片</li><li>ts-byterange：HLS+TS byte range</li><li>mp4-segment：HLS+MP4 切片</li><li>mp4-byterange：HLS/DASH+MP4 byte range</li><li>ts-packed-audio：TS+Packed Audio</li><li>mp4-packed-audio：MP4+Packed Audio</li>DASH格式下SegmentType只能为mp4-byterange<p>默认值：ts-segment<br>注：自适应码流的hls分片格式以此字段为准</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSegmentType(String SegmentType) {
        this.SegmentType = SegmentType;
    }

    public AdaptiveDynamicStreamingTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AdaptiveDynamicStreamingTemplate(AdaptiveDynamicStreamingTemplate source) {
        if (source.Definition != null) {
            this.Definition = new Long(source.Definition);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Format != null) {
            this.Format = new String(source.Format);
        }
        if (source.StreamInfos != null) {
            this.StreamInfos = new AdaptiveStreamTemplate[source.StreamInfos.length];
            for (int i = 0; i < source.StreamInfos.length; i++) {
                this.StreamInfos[i] = new AdaptiveStreamTemplate(source.StreamInfos[i]);
            }
        }
        if (source.DisableHigherVideoBitrate != null) {
            this.DisableHigherVideoBitrate = new Long(source.DisableHigherVideoBitrate);
        }
        if (source.DisableHigherVideoResolution != null) {
            this.DisableHigherVideoResolution = new Long(source.DisableHigherVideoResolution);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.PureAudio != null) {
            this.PureAudio = new Long(source.PureAudio);
        }
        if (source.SegmentType != null) {
            this.SegmentType = new String(source.SegmentType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Definition", this.Definition);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "Format", this.Format);
        this.setParamArrayObj(map, prefix + "StreamInfos.", this.StreamInfos);
        this.setParamSimple(map, prefix + "DisableHigherVideoBitrate", this.DisableHigherVideoBitrate);
        this.setParamSimple(map, prefix + "DisableHigherVideoResolution", this.DisableHigherVideoResolution);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "PureAudio", this.PureAudio);
        this.setParamSimple(map, prefix + "SegmentType", this.SegmentType);

    }
}

