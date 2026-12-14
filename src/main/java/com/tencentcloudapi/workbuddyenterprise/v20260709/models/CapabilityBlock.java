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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CapabilityBlock extends AbstractModel {

    /**
    * <p>块类型：text / image / video，其他取值拒绝</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>文字块正文；Type=text 时必填，最多 2000 字符，不得携带 URL/Poster</p>
    */
    @SerializedName("Text")
    @Expose
    private String Text;

    /**
    * <p>Url</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * <p>图片替代文本 / 视频标题，最多 120 字符</p>
    */
    @SerializedName("Alt")
    @Expose
    private String Alt;

    /**
    * <p>视频封面；Type=video 时 URL 与 Poster 至少一个，只有 Poster 表示仅封面预览</p>
    */
    @SerializedName("Poster")
    @Expose
    private String Poster;

    /**
    * <p>视频时长（秒），仅展示用，0 表示未知，不能为负</p>
    */
    @SerializedName("DurationSeconds")
    @Expose
    private Long DurationSeconds;

    /**
     * Get <p>块类型：text / image / video，其他取值拒绝</p> 
     * @return Type <p>块类型：text / image / video，其他取值拒绝</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>块类型：text / image / video，其他取值拒绝</p>
     * @param Type <p>块类型：text / image / video，其他取值拒绝</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>文字块正文；Type=text 时必填，最多 2000 字符，不得携带 URL/Poster</p> 
     * @return Text <p>文字块正文；Type=text 时必填，最多 2000 字符，不得携带 URL/Poster</p>
     */
    public String getText() {
        return this.Text;
    }

    /**
     * Set <p>文字块正文；Type=text 时必填，最多 2000 字符，不得携带 URL/Poster</p>
     * @param Text <p>文字块正文；Type=text 时必填，最多 2000 字符，不得携带 URL/Poster</p>
     */
    public void setText(String Text) {
        this.Text = Text;
    }

    /**
     * Get <p>Url</p> 
     * @return Url <p>Url</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>Url</p>
     * @param Url <p>Url</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get <p>图片替代文本 / 视频标题，最多 120 字符</p> 
     * @return Alt <p>图片替代文本 / 视频标题，最多 120 字符</p>
     */
    public String getAlt() {
        return this.Alt;
    }

    /**
     * Set <p>图片替代文本 / 视频标题，最多 120 字符</p>
     * @param Alt <p>图片替代文本 / 视频标题，最多 120 字符</p>
     */
    public void setAlt(String Alt) {
        this.Alt = Alt;
    }

    /**
     * Get <p>视频封面；Type=video 时 URL 与 Poster 至少一个，只有 Poster 表示仅封面预览</p> 
     * @return Poster <p>视频封面；Type=video 时 URL 与 Poster 至少一个，只有 Poster 表示仅封面预览</p>
     */
    public String getPoster() {
        return this.Poster;
    }

    /**
     * Set <p>视频封面；Type=video 时 URL 与 Poster 至少一个，只有 Poster 表示仅封面预览</p>
     * @param Poster <p>视频封面；Type=video 时 URL 与 Poster 至少一个，只有 Poster 表示仅封面预览</p>
     */
    public void setPoster(String Poster) {
        this.Poster = Poster;
    }

    /**
     * Get <p>视频时长（秒），仅展示用，0 表示未知，不能为负</p> 
     * @return DurationSeconds <p>视频时长（秒），仅展示用，0 表示未知，不能为负</p>
     */
    public Long getDurationSeconds() {
        return this.DurationSeconds;
    }

    /**
     * Set <p>视频时长（秒），仅展示用，0 表示未知，不能为负</p>
     * @param DurationSeconds <p>视频时长（秒），仅展示用，0 表示未知，不能为负</p>
     */
    public void setDurationSeconds(Long DurationSeconds) {
        this.DurationSeconds = DurationSeconds;
    }

    public CapabilityBlock() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CapabilityBlock(CapabilityBlock source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Text != null) {
            this.Text = new String(source.Text);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.Alt != null) {
            this.Alt = new String(source.Alt);
        }
        if (source.Poster != null) {
            this.Poster = new String(source.Poster);
        }
        if (source.DurationSeconds != null) {
            this.DurationSeconds = new Long(source.DurationSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Text", this.Text);
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamSimple(map, prefix + "Alt", this.Alt);
        this.setParamSimple(map, prefix + "Poster", this.Poster);
        this.setParamSimple(map, prefix + "DurationSeconds", this.DurationSeconds);

    }
}

