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

public class QuestionSplitLayoutOCRRequest extends AbstractModel {

    /**
    * <p>图片/PDF的 Url 地址。要求图片经Base64编码后不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片下载时间不超过 3 秒。图片存储于腾讯云的 Url 可保障更高的下载速度和稳定性，建议图片存储于腾讯云。非腾讯云存储的 Url 速度和稳定性可能受一定影响。</p>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>图片/PDF的 Base64 值。要求Base64不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片的 ImageUrl、ImageBase64 必须提供一个，如果都提供，只使用 ImageUrl。</p>
    */
    @SerializedName("ImageBase64")
    @Expose
    private String ImageBase64;

    /**
    * <p>是否开启PDF识别，默认值为false，开启后可同时支持图片和PDF的识别。</p>
    */
    @SerializedName("IsPdf")
    @Expose
    private Boolean IsPdf;

    /**
    * <p>需要识别的PDF页面的对应页码，仅支持PDF单页识别，当上传文件为PDF且IsPdf参数值为true时有效，默认值为1。</p>
    */
    @SerializedName("PdfPageNumber")
    @Expose
    private Long PdfPageNumber;

    /**
    * <p>是否开启切边增强和弯曲矫正,默认为false不开启,<strong>已经更新多模态大模型版本，效果强劲</strong></p>
    */
    @SerializedName("EnableImageCrop")
    @Expose
    private Boolean EnableImageCrop;

    /**
    * <p>false: 使用当前默认模型返回结构化信息更全面，但检测精度一般<br>true:  使用多模态推理模型，速度更快精度更高，但只返回题目最外层边框</p><p>默认true</p>
    */
    @SerializedName("UseNewModel")
    @Expose
    private Boolean UseNewModel;

    /**
     * Get <p>图片/PDF的 Url 地址。要求图片经Base64编码后不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片下载时间不超过 3 秒。图片存储于腾讯云的 Url 可保障更高的下载速度和稳定性，建议图片存储于腾讯云。非腾讯云存储的 Url 速度和稳定性可能受一定影响。</p> 
     * @return ImageUrl <p>图片/PDF的 Url 地址。要求图片经Base64编码后不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片下载时间不超过 3 秒。图片存储于腾讯云的 Url 可保障更高的下载速度和稳定性，建议图片存储于腾讯云。非腾讯云存储的 Url 速度和稳定性可能受一定影响。</p>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>图片/PDF的 Url 地址。要求图片经Base64编码后不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片下载时间不超过 3 秒。图片存储于腾讯云的 Url 可保障更高的下载速度和稳定性，建议图片存储于腾讯云。非腾讯云存储的 Url 速度和稳定性可能受一定影响。</p>
     * @param ImageUrl <p>图片/PDF的 Url 地址。要求图片经Base64编码后不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片下载时间不超过 3 秒。图片存储于腾讯云的 Url 可保障更高的下载速度和稳定性，建议图片存储于腾讯云。非腾讯云存储的 Url 速度和稳定性可能受一定影响。</p>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>图片/PDF的 Base64 值。要求Base64不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片的 ImageUrl、ImageBase64 必须提供一个，如果都提供，只使用 ImageUrl。</p> 
     * @return ImageBase64 <p>图片/PDF的 Base64 值。要求Base64不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片的 ImageUrl、ImageBase64 必须提供一个，如果都提供，只使用 ImageUrl。</p>
     */
    public String getImageBase64() {
        return this.ImageBase64;
    }

    /**
     * Set <p>图片/PDF的 Base64 值。要求Base64不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片的 ImageUrl、ImageBase64 必须提供一个，如果都提供，只使用 ImageUrl。</p>
     * @param ImageBase64 <p>图片/PDF的 Base64 值。要求Base64不超过10M，分辨率建议600*800以上，支持PNG、JPG、JPEG、BMP、PDF格式。图片的 ImageUrl、ImageBase64 必须提供一个，如果都提供，只使用 ImageUrl。</p>
     */
    public void setImageBase64(String ImageBase64) {
        this.ImageBase64 = ImageBase64;
    }

    /**
     * Get <p>是否开启PDF识别，默认值为false，开启后可同时支持图片和PDF的识别。</p> 
     * @return IsPdf <p>是否开启PDF识别，默认值为false，开启后可同时支持图片和PDF的识别。</p>
     */
    public Boolean getIsPdf() {
        return this.IsPdf;
    }

    /**
     * Set <p>是否开启PDF识别，默认值为false，开启后可同时支持图片和PDF的识别。</p>
     * @param IsPdf <p>是否开启PDF识别，默认值为false，开启后可同时支持图片和PDF的识别。</p>
     */
    public void setIsPdf(Boolean IsPdf) {
        this.IsPdf = IsPdf;
    }

    /**
     * Get <p>需要识别的PDF页面的对应页码，仅支持PDF单页识别，当上传文件为PDF且IsPdf参数值为true时有效，默认值为1。</p> 
     * @return PdfPageNumber <p>需要识别的PDF页面的对应页码，仅支持PDF单页识别，当上传文件为PDF且IsPdf参数值为true时有效，默认值为1。</p>
     */
    public Long getPdfPageNumber() {
        return this.PdfPageNumber;
    }

    /**
     * Set <p>需要识别的PDF页面的对应页码，仅支持PDF单页识别，当上传文件为PDF且IsPdf参数值为true时有效，默认值为1。</p>
     * @param PdfPageNumber <p>需要识别的PDF页面的对应页码，仅支持PDF单页识别，当上传文件为PDF且IsPdf参数值为true时有效，默认值为1。</p>
     */
    public void setPdfPageNumber(Long PdfPageNumber) {
        this.PdfPageNumber = PdfPageNumber;
    }

    /**
     * Get <p>是否开启切边增强和弯曲矫正,默认为false不开启,<strong>已经更新多模态大模型版本，效果强劲</strong></p> 
     * @return EnableImageCrop <p>是否开启切边增强和弯曲矫正,默认为false不开启,<strong>已经更新多模态大模型版本，效果强劲</strong></p>
     */
    public Boolean getEnableImageCrop() {
        return this.EnableImageCrop;
    }

    /**
     * Set <p>是否开启切边增强和弯曲矫正,默认为false不开启,<strong>已经更新多模态大模型版本，效果强劲</strong></p>
     * @param EnableImageCrop <p>是否开启切边增强和弯曲矫正,默认为false不开启,<strong>已经更新多模态大模型版本，效果强劲</strong></p>
     */
    public void setEnableImageCrop(Boolean EnableImageCrop) {
        this.EnableImageCrop = EnableImageCrop;
    }

    /**
     * Get <p>false: 使用当前默认模型返回结构化信息更全面，但检测精度一般<br>true:  使用多模态推理模型，速度更快精度更高，但只返回题目最外层边框</p><p>默认true</p> 
     * @return UseNewModel <p>false: 使用当前默认模型返回结构化信息更全面，但检测精度一般<br>true:  使用多模态推理模型，速度更快精度更高，但只返回题目最外层边框</p><p>默认true</p>
     */
    public Boolean getUseNewModel() {
        return this.UseNewModel;
    }

    /**
     * Set <p>false: 使用当前默认模型返回结构化信息更全面，但检测精度一般<br>true:  使用多模态推理模型，速度更快精度更高，但只返回题目最外层边框</p><p>默认true</p>
     * @param UseNewModel <p>false: 使用当前默认模型返回结构化信息更全面，但检测精度一般<br>true:  使用多模态推理模型，速度更快精度更高，但只返回题目最外层边框</p><p>默认true</p>
     */
    public void setUseNewModel(Boolean UseNewModel) {
        this.UseNewModel = UseNewModel;
    }

    public QuestionSplitLayoutOCRRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuestionSplitLayoutOCRRequest(QuestionSplitLayoutOCRRequest source) {
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.ImageBase64 != null) {
            this.ImageBase64 = new String(source.ImageBase64);
        }
        if (source.IsPdf != null) {
            this.IsPdf = new Boolean(source.IsPdf);
        }
        if (source.PdfPageNumber != null) {
            this.PdfPageNumber = new Long(source.PdfPageNumber);
        }
        if (source.EnableImageCrop != null) {
            this.EnableImageCrop = new Boolean(source.EnableImageCrop);
        }
        if (source.UseNewModel != null) {
            this.UseNewModel = new Boolean(source.UseNewModel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamSimple(map, prefix + "ImageBase64", this.ImageBase64);
        this.setParamSimple(map, prefix + "IsPdf", this.IsPdf);
        this.setParamSimple(map, prefix + "PdfPageNumber", this.PdfPageNumber);
        this.setParamSimple(map, prefix + "EnableImageCrop", this.EnableImageCrop);
        this.setParamSimple(map, prefix + "UseNewModel", this.UseNewModel);

    }
}

