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
package com.tencentcloudapi.lkeap.v20240522.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateReconstructDocumentFlowRequest extends AbstractModel {

    /**
    * <p>文件类型。<strong>支持的文件类型：</strong>- <code>WPS、PDF</code>、<code>DOC</code>、<code>DOCX</code>、<code>XLS</code>、<code>XLSX</code>、<code>PPT</code>、<code>PPTX</code>、<code>MD</code>、<code>TXT</code>、<code>PNG</code>、<code>JPG</code>、<code>JPEG</code>、<code>CSV</code>、<code>HTML</code>、<code>EPUB</code>、<code>BMP</code>、<code>GIF</code>、<code>WEBP</code>、<code>HEIC</code>、<code>TIFF</code>、<code>HEIF</code> <strong>支持的文件大小：</strong> - <code>PDF</code> 最大300M - <code>WPS</code>、<code>DOCX</code>、<code>DOC</code>、<code>PPT</code>、<code>PPTX</code> 最大 200M - <code>TXT</code>、<code>MD</code> 最大10M - 其他 最大20M</p>
    */
    @SerializedName("FileType")
    @Expose
    private String FileType;

    /**
    * <p>说明：文件的 URL 地址。<br>备注：文件存储于腾讯云的 URL 可保障更高的下载速度和稳定性，建议文件存储于腾讯云。 非腾讯云存储的 URL 速度和稳定性可能受一定影响。<br>参考：<a href="https://cloud.tencent.com/document/product/436/7749">腾讯云COS文档</a></p>
    */
    @SerializedName("FileUrl")
    @Expose
    private String FileUrl;

    /**
    * <p>文件的 Base64 值。<br>支持的文件类型： PNG、JPG、JPEG、PDF、GIF、BMP、TIFF<br>支持的文件大小：所下载文件经Base64编码后不超过 8M。文件下载时间不超过 3 秒。<br>支持的图片像素：单边介于20-10000px之间。<br>文件的 FileUrl、FileBase64 必须提供一个，如果都提供，只使用 FileUrl。</p>
    */
    @SerializedName("FileBase64")
    @Expose
    private String FileBase64;

    /**
    * <p>说明：文档的起始页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的起始页码，识别的页码包含当前值。<br>默认值：无</p>
    */
    @SerializedName("FileStartPageNumber")
    @Expose
    private Long FileStartPageNumber;

    /**
    * <p>说明：文档的结束页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的结束页码，识别的页码包含当前值。<br>默认值：无</p>
    */
    @SerializedName("FileEndPageNumber")
    @Expose
    private Long FileEndPageNumber;

    /**
    * <p>说明：创建文档解析任务配置信息。<br>备注：可设置结果的返回格式<br>默认值：无</p>
    */
    @SerializedName("Config")
    @Expose
    private CreateReconstructDocumentFlowConfig Config;

    /**
     * Get <p>文件类型。<strong>支持的文件类型：</strong>- <code>WPS、PDF</code>、<code>DOC</code>、<code>DOCX</code>、<code>XLS</code>、<code>XLSX</code>、<code>PPT</code>、<code>PPTX</code>、<code>MD</code>、<code>TXT</code>、<code>PNG</code>、<code>JPG</code>、<code>JPEG</code>、<code>CSV</code>、<code>HTML</code>、<code>EPUB</code>、<code>BMP</code>、<code>GIF</code>、<code>WEBP</code>、<code>HEIC</code>、<code>TIFF</code>、<code>HEIF</code> <strong>支持的文件大小：</strong> - <code>PDF</code> 最大300M - <code>WPS</code>、<code>DOCX</code>、<code>DOC</code>、<code>PPT</code>、<code>PPTX</code> 最大 200M - <code>TXT</code>、<code>MD</code> 最大10M - 其他 最大20M</p> 
     * @return FileType <p>文件类型。<strong>支持的文件类型：</strong>- <code>WPS、PDF</code>、<code>DOC</code>、<code>DOCX</code>、<code>XLS</code>、<code>XLSX</code>、<code>PPT</code>、<code>PPTX</code>、<code>MD</code>、<code>TXT</code>、<code>PNG</code>、<code>JPG</code>、<code>JPEG</code>、<code>CSV</code>、<code>HTML</code>、<code>EPUB</code>、<code>BMP</code>、<code>GIF</code>、<code>WEBP</code>、<code>HEIC</code>、<code>TIFF</code>、<code>HEIF</code> <strong>支持的文件大小：</strong> - <code>PDF</code> 最大300M - <code>WPS</code>、<code>DOCX</code>、<code>DOC</code>、<code>PPT</code>、<code>PPTX</code> 最大 200M - <code>TXT</code>、<code>MD</code> 最大10M - 其他 最大20M</p>
     */
    public String getFileType() {
        return this.FileType;
    }

    /**
     * Set <p>文件类型。<strong>支持的文件类型：</strong>- <code>WPS、PDF</code>、<code>DOC</code>、<code>DOCX</code>、<code>XLS</code>、<code>XLSX</code>、<code>PPT</code>、<code>PPTX</code>、<code>MD</code>、<code>TXT</code>、<code>PNG</code>、<code>JPG</code>、<code>JPEG</code>、<code>CSV</code>、<code>HTML</code>、<code>EPUB</code>、<code>BMP</code>、<code>GIF</code>、<code>WEBP</code>、<code>HEIC</code>、<code>TIFF</code>、<code>HEIF</code> <strong>支持的文件大小：</strong> - <code>PDF</code> 最大300M - <code>WPS</code>、<code>DOCX</code>、<code>DOC</code>、<code>PPT</code>、<code>PPTX</code> 最大 200M - <code>TXT</code>、<code>MD</code> 最大10M - 其他 最大20M</p>
     * @param FileType <p>文件类型。<strong>支持的文件类型：</strong>- <code>WPS、PDF</code>、<code>DOC</code>、<code>DOCX</code>、<code>XLS</code>、<code>XLSX</code>、<code>PPT</code>、<code>PPTX</code>、<code>MD</code>、<code>TXT</code>、<code>PNG</code>、<code>JPG</code>、<code>JPEG</code>、<code>CSV</code>、<code>HTML</code>、<code>EPUB</code>、<code>BMP</code>、<code>GIF</code>、<code>WEBP</code>、<code>HEIC</code>、<code>TIFF</code>、<code>HEIF</code> <strong>支持的文件大小：</strong> - <code>PDF</code> 最大300M - <code>WPS</code>、<code>DOCX</code>、<code>DOC</code>、<code>PPT</code>、<code>PPTX</code> 最大 200M - <code>TXT</code>、<code>MD</code> 最大10M - 其他 最大20M</p>
     */
    public void setFileType(String FileType) {
        this.FileType = FileType;
    }

    /**
     * Get <p>说明：文件的 URL 地址。<br>备注：文件存储于腾讯云的 URL 可保障更高的下载速度和稳定性，建议文件存储于腾讯云。 非腾讯云存储的 URL 速度和稳定性可能受一定影响。<br>参考：<a href="https://cloud.tencent.com/document/product/436/7749">腾讯云COS文档</a></p> 
     * @return FileUrl <p>说明：文件的 URL 地址。<br>备注：文件存储于腾讯云的 URL 可保障更高的下载速度和稳定性，建议文件存储于腾讯云。 非腾讯云存储的 URL 速度和稳定性可能受一定影响。<br>参考：<a href="https://cloud.tencent.com/document/product/436/7749">腾讯云COS文档</a></p>
     */
    public String getFileUrl() {
        return this.FileUrl;
    }

    /**
     * Set <p>说明：文件的 URL 地址。<br>备注：文件存储于腾讯云的 URL 可保障更高的下载速度和稳定性，建议文件存储于腾讯云。 非腾讯云存储的 URL 速度和稳定性可能受一定影响。<br>参考：<a href="https://cloud.tencent.com/document/product/436/7749">腾讯云COS文档</a></p>
     * @param FileUrl <p>说明：文件的 URL 地址。<br>备注：文件存储于腾讯云的 URL 可保障更高的下载速度和稳定性，建议文件存储于腾讯云。 非腾讯云存储的 URL 速度和稳定性可能受一定影响。<br>参考：<a href="https://cloud.tencent.com/document/product/436/7749">腾讯云COS文档</a></p>
     */
    public void setFileUrl(String FileUrl) {
        this.FileUrl = FileUrl;
    }

    /**
     * Get <p>文件的 Base64 值。<br>支持的文件类型： PNG、JPG、JPEG、PDF、GIF、BMP、TIFF<br>支持的文件大小：所下载文件经Base64编码后不超过 8M。文件下载时间不超过 3 秒。<br>支持的图片像素：单边介于20-10000px之间。<br>文件的 FileUrl、FileBase64 必须提供一个，如果都提供，只使用 FileUrl。</p> 
     * @return FileBase64 <p>文件的 Base64 值。<br>支持的文件类型： PNG、JPG、JPEG、PDF、GIF、BMP、TIFF<br>支持的文件大小：所下载文件经Base64编码后不超过 8M。文件下载时间不超过 3 秒。<br>支持的图片像素：单边介于20-10000px之间。<br>文件的 FileUrl、FileBase64 必须提供一个，如果都提供，只使用 FileUrl。</p>
     */
    public String getFileBase64() {
        return this.FileBase64;
    }

    /**
     * Set <p>文件的 Base64 值。<br>支持的文件类型： PNG、JPG、JPEG、PDF、GIF、BMP、TIFF<br>支持的文件大小：所下载文件经Base64编码后不超过 8M。文件下载时间不超过 3 秒。<br>支持的图片像素：单边介于20-10000px之间。<br>文件的 FileUrl、FileBase64 必须提供一个，如果都提供，只使用 FileUrl。</p>
     * @param FileBase64 <p>文件的 Base64 值。<br>支持的文件类型： PNG、JPG、JPEG、PDF、GIF、BMP、TIFF<br>支持的文件大小：所下载文件经Base64编码后不超过 8M。文件下载时间不超过 3 秒。<br>支持的图片像素：单边介于20-10000px之间。<br>文件的 FileUrl、FileBase64 必须提供一个，如果都提供，只使用 FileUrl。</p>
     */
    public void setFileBase64(String FileBase64) {
        this.FileBase64 = FileBase64;
    }

    /**
     * Get <p>说明：文档的起始页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的起始页码，识别的页码包含当前值。<br>默认值：无</p> 
     * @return FileStartPageNumber <p>说明：文档的起始页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的起始页码，识别的页码包含当前值。<br>默认值：无</p>
     */
    public Long getFileStartPageNumber() {
        return this.FileStartPageNumber;
    }

    /**
     * Set <p>说明：文档的起始页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的起始页码，识别的页码包含当前值。<br>默认值：无</p>
     * @param FileStartPageNumber <p>说明：文档的起始页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的起始页码，识别的页码包含当前值。<br>默认值：无</p>
     */
    public void setFileStartPageNumber(Long FileStartPageNumber) {
        this.FileStartPageNumber = FileStartPageNumber;
    }

    /**
     * Get <p>说明：文档的结束页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的结束页码，识别的页码包含当前值。<br>默认值：无</p> 
     * @return FileEndPageNumber <p>说明：文档的结束页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的结束页码，识别的页码包含当前值。<br>默认值：无</p>
     */
    public Long getFileEndPageNumber() {
        return this.FileEndPageNumber;
    }

    /**
     * Set <p>说明：文档的结束页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的结束页码，识别的页码包含当前值。<br>默认值：无</p>
     * @param FileEndPageNumber <p>说明：文档的结束页码。<br>备注：当传入文件是PDF、PDF、PPT、PPTX、DOC类型时，用来指定识别的结束页码，识别的页码包含当前值。<br>默认值：无</p>
     */
    public void setFileEndPageNumber(Long FileEndPageNumber) {
        this.FileEndPageNumber = FileEndPageNumber;
    }

    /**
     * Get <p>说明：创建文档解析任务配置信息。<br>备注：可设置结果的返回格式<br>默认值：无</p> 
     * @return Config <p>说明：创建文档解析任务配置信息。<br>备注：可设置结果的返回格式<br>默认值：无</p>
     */
    public CreateReconstructDocumentFlowConfig getConfig() {
        return this.Config;
    }

    /**
     * Set <p>说明：创建文档解析任务配置信息。<br>备注：可设置结果的返回格式<br>默认值：无</p>
     * @param Config <p>说明：创建文档解析任务配置信息。<br>备注：可设置结果的返回格式<br>默认值：无</p>
     */
    public void setConfig(CreateReconstructDocumentFlowConfig Config) {
        this.Config = Config;
    }

    public CreateReconstructDocumentFlowRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateReconstructDocumentFlowRequest(CreateReconstructDocumentFlowRequest source) {
        if (source.FileType != null) {
            this.FileType = new String(source.FileType);
        }
        if (source.FileUrl != null) {
            this.FileUrl = new String(source.FileUrl);
        }
        if (source.FileBase64 != null) {
            this.FileBase64 = new String(source.FileBase64);
        }
        if (source.FileStartPageNumber != null) {
            this.FileStartPageNumber = new Long(source.FileStartPageNumber);
        }
        if (source.FileEndPageNumber != null) {
            this.FileEndPageNumber = new Long(source.FileEndPageNumber);
        }
        if (source.Config != null) {
            this.Config = new CreateReconstructDocumentFlowConfig(source.Config);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileType", this.FileType);
        this.setParamSimple(map, prefix + "FileUrl", this.FileUrl);
        this.setParamSimple(map, prefix + "FileBase64", this.FileBase64);
        this.setParamSimple(map, prefix + "FileStartPageNumber", this.FileStartPageNumber);
        this.setParamSimple(map, prefix + "FileEndPageNumber", this.FileEndPageNumber);
        this.setParamObj(map, prefix + "Config.", this.Config);

    }
}

