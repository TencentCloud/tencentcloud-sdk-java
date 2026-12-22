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
package com.tencentcloudapi.ams.v20201229.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAudioModerationSyncTaskRequest extends AbstractModel {

    /**
    * <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
    */
    @SerializedName("BizType")
    @Expose
    private String BizType;

    /**
    * <p>数据标识，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
    */
    @SerializedName("DataId")
    @Expose
    private String DataId;

    /**
    * <p>音频文件资源格式，当前支持格式：wav、mp3、m4a，请按照实际文件格式填入。</p>
    */
    @SerializedName("FileFormat")
    @Expose
    private String FileFormat;

    /**
    * <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>数据Base64编码，短音频同步接口仅支持传入音频内容；<br>支持范围：文件大小不能超过5M，时长不可超过60s；<br>支持格式：wav (PCM编码)、mp3、m4a (采样率：16kHz~48kHz，位深：16bit 小端，声道数：单声道/双声道，建议格式：16kHz/16bit/单声道)。</p>
    */
    @SerializedName("FileContent")
    @Expose
    private String FileContent;

    /**
    * <p>音频资源访问链接，与FileContent参数必须二选一输入；<br>支持范围及格式：同FileContent；</p>
    */
    @SerializedName("FileUrl")
    @Expose
    private String FileUrl;

    /**
    * <p>业务自定的业务Tag</p>
    */
    @SerializedName("BizTag")
    @Expose
    private String BizTag;

    /**
     * Get <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p> 
     * @return BizType <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     */
    public String getBizType() {
        return this.BizType;
    }

    /**
     * Set <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     * @param BizType <p>Biztype为策略的具体的编号，用于接口调度，在内容安全控制台中可配置。不同Biztype关联不同的业务场景与识别能力策略，调用前请确认正确的Biztype。Biztype仅为数字、字母与下划线的组合，长度为3-32个字符；调用时不传入Biztype代表采用默认的识别策略。</p>
     */
    public void setBizType(String BizType) {
        this.BizType = BizType;
    }

    /**
     * Get <p>数据标识，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p> 
     * @return DataId <p>数据标识，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public String getDataId() {
        return this.DataId;
    }

    /**
     * Set <p>数据标识，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     * @param DataId <p>数据标识，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public void setDataId(String DataId) {
        this.DataId = DataId;
    }

    /**
     * Get <p>音频文件资源格式，当前支持格式：wav、mp3、m4a，请按照实际文件格式填入。</p> 
     * @return FileFormat <p>音频文件资源格式，当前支持格式：wav、mp3、m4a，请按照实际文件格式填入。</p>
     */
    public String getFileFormat() {
        return this.FileFormat;
    }

    /**
     * Set <p>音频文件资源格式，当前支持格式：wav、mp3、m4a，请按照实际文件格式填入。</p>
     * @param FileFormat <p>音频文件资源格式，当前支持格式：wav、mp3、m4a，请按照实际文件格式填入。</p>
     */
    public void setFileFormat(String FileFormat) {
        this.FileFormat = FileFormat;
    }

    /**
     * Get <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p> 
     * @return Name <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     * @param Name <p>文件名称，可以由英文字母、数字、下划线、-、@#组成，不超过64个字符</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>数据Base64编码，短音频同步接口仅支持传入音频内容；<br>支持范围：文件大小不能超过5M，时长不可超过60s；<br>支持格式：wav (PCM编码)、mp3、m4a (采样率：16kHz~48kHz，位深：16bit 小端，声道数：单声道/双声道，建议格式：16kHz/16bit/单声道)。</p> 
     * @return FileContent <p>数据Base64编码，短音频同步接口仅支持传入音频内容；<br>支持范围：文件大小不能超过5M，时长不可超过60s；<br>支持格式：wav (PCM编码)、mp3、m4a (采样率：16kHz~48kHz，位深：16bit 小端，声道数：单声道/双声道，建议格式：16kHz/16bit/单声道)。</p>
     */
    public String getFileContent() {
        return this.FileContent;
    }

    /**
     * Set <p>数据Base64编码，短音频同步接口仅支持传入音频内容；<br>支持范围：文件大小不能超过5M，时长不可超过60s；<br>支持格式：wav (PCM编码)、mp3、m4a (采样率：16kHz~48kHz，位深：16bit 小端，声道数：单声道/双声道，建议格式：16kHz/16bit/单声道)。</p>
     * @param FileContent <p>数据Base64编码，短音频同步接口仅支持传入音频内容；<br>支持范围：文件大小不能超过5M，时长不可超过60s；<br>支持格式：wav (PCM编码)、mp3、m4a (采样率：16kHz~48kHz，位深：16bit 小端，声道数：单声道/双声道，建议格式：16kHz/16bit/单声道)。</p>
     */
    public void setFileContent(String FileContent) {
        this.FileContent = FileContent;
    }

    /**
     * Get <p>音频资源访问链接，与FileContent参数必须二选一输入；<br>支持范围及格式：同FileContent；</p> 
     * @return FileUrl <p>音频资源访问链接，与FileContent参数必须二选一输入；<br>支持范围及格式：同FileContent；</p>
     */
    public String getFileUrl() {
        return this.FileUrl;
    }

    /**
     * Set <p>音频资源访问链接，与FileContent参数必须二选一输入；<br>支持范围及格式：同FileContent；</p>
     * @param FileUrl <p>音频资源访问链接，与FileContent参数必须二选一输入；<br>支持范围及格式：同FileContent；</p>
     */
    public void setFileUrl(String FileUrl) {
        this.FileUrl = FileUrl;
    }

    /**
     * Get <p>业务自定的业务Tag</p> 
     * @return BizTag <p>业务自定的业务Tag</p>
     */
    public String getBizTag() {
        return this.BizTag;
    }

    /**
     * Set <p>业务自定的业务Tag</p>
     * @param BizTag <p>业务自定的业务Tag</p>
     */
    public void setBizTag(String BizTag) {
        this.BizTag = BizTag;
    }

    public CreateAudioModerationSyncTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAudioModerationSyncTaskRequest(CreateAudioModerationSyncTaskRequest source) {
        if (source.BizType != null) {
            this.BizType = new String(source.BizType);
        }
        if (source.DataId != null) {
            this.DataId = new String(source.DataId);
        }
        if (source.FileFormat != null) {
            this.FileFormat = new String(source.FileFormat);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.FileContent != null) {
            this.FileContent = new String(source.FileContent);
        }
        if (source.FileUrl != null) {
            this.FileUrl = new String(source.FileUrl);
        }
        if (source.BizTag != null) {
            this.BizTag = new String(source.BizTag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BizType", this.BizType);
        this.setParamSimple(map, prefix + "DataId", this.DataId);
        this.setParamSimple(map, prefix + "FileFormat", this.FileFormat);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "FileContent", this.FileContent);
        this.setParamSimple(map, prefix + "FileUrl", this.FileUrl);
        this.setParamSimple(map, prefix + "BizTag", this.BizTag);

    }
}

