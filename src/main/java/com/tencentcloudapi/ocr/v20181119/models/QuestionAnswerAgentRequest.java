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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QuestionAnswerAgentRequest extends AbstractModel {

    /**
    * <p>图片的 Base64 值，不包含 data: 前缀，解码后不超过 20MB。支持 PNG、JPG、JPEG、BMP、GIF、WEBP、HEIC、HEIF、TIFF 格式。ImageBase64 与 ImageUrl 至少需传入其一，都传入时以 ImageBase64 为准。</p>
    */
    @SerializedName("ImageBase64")
    @Expose
    private String ImageBase64;

    /**
    * <p>图片的 URL 地址，最大长度 2048 字符，图片下载时间不超过 3 秒。支持格式同 ImageBase64。建议图片存储于腾讯云，可保障更高的下载速度和稳定性。</p>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>是否开启切边增强（含弯曲矫正与方向矫正）。默认为 true。关闭时不返回 ImagePreprocess 事件；开启后增强失败会自动使用原图继续处理，不影响结果返回。</p>
    */
    @SerializedName("EnableCropEnhance")
    @Expose
    private Boolean EnableCropEnhance;

    /**
    * <p>是否补齐题干与作答应答原文。默认为 false。开启后会在 Complete 事件中补齐 Question 与 Answer 的文本内容，并额外返回 Struct 阶段的 Progress 事件，处理耗时相应增加。</p>
    */
    @SerializedName("EnableQuestionText")
    @Expose
    private Boolean EnableQuestionText;

    /**
    * <p>题目信息输出配置。当前版本暂不生效，可省略。</p>
    */
    @SerializedName("QuestionConfigMap")
    @Expose
    private QuestionConfig QuestionConfigMap;

    /**
     * Get <p>图片的 Base64 值，不包含 data: 前缀，解码后不超过 20MB。支持 PNG、JPG、JPEG、BMP、GIF、WEBP、HEIC、HEIF、TIFF 格式。ImageBase64 与 ImageUrl 至少需传入其一，都传入时以 ImageBase64 为准。</p> 
     * @return ImageBase64 <p>图片的 Base64 值，不包含 data: 前缀，解码后不超过 20MB。支持 PNG、JPG、JPEG、BMP、GIF、WEBP、HEIC、HEIF、TIFF 格式。ImageBase64 与 ImageUrl 至少需传入其一，都传入时以 ImageBase64 为准。</p>
     */
    public String getImageBase64() {
        return this.ImageBase64;
    }

    /**
     * Set <p>图片的 Base64 值，不包含 data: 前缀，解码后不超过 20MB。支持 PNG、JPG、JPEG、BMP、GIF、WEBP、HEIC、HEIF、TIFF 格式。ImageBase64 与 ImageUrl 至少需传入其一，都传入时以 ImageBase64 为准。</p>
     * @param ImageBase64 <p>图片的 Base64 值，不包含 data: 前缀，解码后不超过 20MB。支持 PNG、JPG、JPEG、BMP、GIF、WEBP、HEIC、HEIF、TIFF 格式。ImageBase64 与 ImageUrl 至少需传入其一，都传入时以 ImageBase64 为准。</p>
     */
    public void setImageBase64(String ImageBase64) {
        this.ImageBase64 = ImageBase64;
    }

    /**
     * Get <p>图片的 URL 地址，最大长度 2048 字符，图片下载时间不超过 3 秒。支持格式同 ImageBase64。建议图片存储于腾讯云，可保障更高的下载速度和稳定性。</p> 
     * @return ImageUrl <p>图片的 URL 地址，最大长度 2048 字符，图片下载时间不超过 3 秒。支持格式同 ImageBase64。建议图片存储于腾讯云，可保障更高的下载速度和稳定性。</p>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>图片的 URL 地址，最大长度 2048 字符，图片下载时间不超过 3 秒。支持格式同 ImageBase64。建议图片存储于腾讯云，可保障更高的下载速度和稳定性。</p>
     * @param ImageUrl <p>图片的 URL 地址，最大长度 2048 字符，图片下载时间不超过 3 秒。支持格式同 ImageBase64。建议图片存储于腾讯云，可保障更高的下载速度和稳定性。</p>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>是否开启切边增强（含弯曲矫正与方向矫正）。默认为 true。关闭时不返回 ImagePreprocess 事件；开启后增强失败会自动使用原图继续处理，不影响结果返回。</p> 
     * @return EnableCropEnhance <p>是否开启切边增强（含弯曲矫正与方向矫正）。默认为 true。关闭时不返回 ImagePreprocess 事件；开启后增强失败会自动使用原图继续处理，不影响结果返回。</p>
     */
    public Boolean getEnableCropEnhance() {
        return this.EnableCropEnhance;
    }

    /**
     * Set <p>是否开启切边增强（含弯曲矫正与方向矫正）。默认为 true。关闭时不返回 ImagePreprocess 事件；开启后增强失败会自动使用原图继续处理，不影响结果返回。</p>
     * @param EnableCropEnhance <p>是否开启切边增强（含弯曲矫正与方向矫正）。默认为 true。关闭时不返回 ImagePreprocess 事件；开启后增强失败会自动使用原图继续处理，不影响结果返回。</p>
     */
    public void setEnableCropEnhance(Boolean EnableCropEnhance) {
        this.EnableCropEnhance = EnableCropEnhance;
    }

    /**
     * Get <p>是否补齐题干与作答应答原文。默认为 false。开启后会在 Complete 事件中补齐 Question 与 Answer 的文本内容，并额外返回 Struct 阶段的 Progress 事件，处理耗时相应增加。</p> 
     * @return EnableQuestionText <p>是否补齐题干与作答应答原文。默认为 false。开启后会在 Complete 事件中补齐 Question 与 Answer 的文本内容，并额外返回 Struct 阶段的 Progress 事件，处理耗时相应增加。</p>
     */
    public Boolean getEnableQuestionText() {
        return this.EnableQuestionText;
    }

    /**
     * Set <p>是否补齐题干与作答应答原文。默认为 false。开启后会在 Complete 事件中补齐 Question 与 Answer 的文本内容，并额外返回 Struct 阶段的 Progress 事件，处理耗时相应增加。</p>
     * @param EnableQuestionText <p>是否补齐题干与作答应答原文。默认为 false。开启后会在 Complete 事件中补齐 Question 与 Answer 的文本内容，并额外返回 Struct 阶段的 Progress 事件，处理耗时相应增加。</p>
     */
    public void setEnableQuestionText(Boolean EnableQuestionText) {
        this.EnableQuestionText = EnableQuestionText;
    }

    /**
     * Get <p>题目信息输出配置。当前版本暂不生效，可省略。</p> 
     * @return QuestionConfigMap <p>题目信息输出配置。当前版本暂不生效，可省略。</p>
     */
    public QuestionConfig getQuestionConfigMap() {
        return this.QuestionConfigMap;
    }

    /**
     * Set <p>题目信息输出配置。当前版本暂不生效，可省略。</p>
     * @param QuestionConfigMap <p>题目信息输出配置。当前版本暂不生效，可省略。</p>
     */
    public void setQuestionConfigMap(QuestionConfig QuestionConfigMap) {
        this.QuestionConfigMap = QuestionConfigMap;
    }

    public QuestionAnswerAgentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuestionAnswerAgentRequest(QuestionAnswerAgentRequest source) {
        if (source.ImageBase64 != null) {
            this.ImageBase64 = new String(source.ImageBase64);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.EnableCropEnhance != null) {
            this.EnableCropEnhance = new Boolean(source.EnableCropEnhance);
        }
        if (source.EnableQuestionText != null) {
            this.EnableQuestionText = new Boolean(source.EnableQuestionText);
        }
        if (source.QuestionConfigMap != null) {
            this.QuestionConfigMap = new QuestionConfig(source.QuestionConfigMap);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageBase64", this.ImageBase64);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "EnableCropEnhance", this.EnableCropEnhance);
        this.setParamSimple(map, prefix + "EnableQuestionText", this.EnableQuestionText);
        this.setParamObj(map, prefix + "QuestionConfigMap.", this.QuestionConfigMap);

    }
}

