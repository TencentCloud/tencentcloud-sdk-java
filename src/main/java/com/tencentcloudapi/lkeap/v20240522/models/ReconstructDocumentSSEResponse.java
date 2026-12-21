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

public class ReconstructDocumentSSEResponse extends SSEResponseModel {

    /**
    * <p>任务ID。本次请求的唯一标识</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>响应类型。1：返回进度信息， 2：返回解析结果</p>
    */
    @SerializedName("ResponseType")
    @Expose
    private String ResponseType;

    /**
    * <p>进度。0~100</p>
    */
    @SerializedName("Progress")
    @Expose
    private String Progress;

    /**
    * <p>进度信息。</p>
    */
    @SerializedName("ProgressMessage")
    @Expose
    private String ProgressMessage;

    /**
    * <p>文档解析结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含<em>.md、</em>.json以及images文件夹。</p>
    */
    @SerializedName("DocumentRecognizeResultUrl")
    @Expose
    private String DocumentRecognizeResultUrl;

    /**
    * <p>文档解析失败的页码。</p>
    */
    @SerializedName("FailedPages")
    @Expose
    private ReconstructDocumentFailedPage [] FailedPages;

    /**
    * <p>文档解析失败页数</p>
    */
    @SerializedName("FailPageNum")
    @Expose
    private Long FailPageNum;

    /**
    * <p>文档解析成功页数</p>
    */
    @SerializedName("SuccessPageNum")
    @Expose
    private Long SuccessPageNum;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>任务ID。本次请求的唯一标识</p> 
     * @return TaskId <p>任务ID。本次请求的唯一标识</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务ID。本次请求的唯一标识</p>
     * @param TaskId <p>任务ID。本次请求的唯一标识</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>响应类型。1：返回进度信息， 2：返回解析结果</p> 
     * @return ResponseType <p>响应类型。1：返回进度信息， 2：返回解析结果</p>
     */
    public String getResponseType() {
        return this.ResponseType;
    }

    /**
     * Set <p>响应类型。1：返回进度信息， 2：返回解析结果</p>
     * @param ResponseType <p>响应类型。1：返回进度信息， 2：返回解析结果</p>
     */
    public void setResponseType(String ResponseType) {
        this.ResponseType = ResponseType;
    }

    /**
     * Get <p>进度。0~100</p> 
     * @return Progress <p>进度。0~100</p>
     */
    public String getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>进度。0~100</p>
     * @param Progress <p>进度。0~100</p>
     */
    public void setProgress(String Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>进度信息。</p> 
     * @return ProgressMessage <p>进度信息。</p>
     */
    public String getProgressMessage() {
        return this.ProgressMessage;
    }

    /**
     * Set <p>进度信息。</p>
     * @param ProgressMessage <p>进度信息。</p>
     */
    public void setProgressMessage(String ProgressMessage) {
        this.ProgressMessage = ProgressMessage;
    }

    /**
     * Get <p>文档解析结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含<em>.md、</em>.json以及images文件夹。</p> 
     * @return DocumentRecognizeResultUrl <p>文档解析结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含<em>.md、</em>.json以及images文件夹。</p>
     */
    public String getDocumentRecognizeResultUrl() {
        return this.DocumentRecognizeResultUrl;
    }

    /**
     * Set <p>文档解析结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含<em>.md、</em>.json以及images文件夹。</p>
     * @param DocumentRecognizeResultUrl <p>文档解析结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含<em>.md、</em>.json以及images文件夹。</p>
     */
    public void setDocumentRecognizeResultUrl(String DocumentRecognizeResultUrl) {
        this.DocumentRecognizeResultUrl = DocumentRecognizeResultUrl;
    }

    /**
     * Get <p>文档解析失败的页码。</p> 
     * @return FailedPages <p>文档解析失败的页码。</p>
     */
    public ReconstructDocumentFailedPage [] getFailedPages() {
        return this.FailedPages;
    }

    /**
     * Set <p>文档解析失败的页码。</p>
     * @param FailedPages <p>文档解析失败的页码。</p>
     */
    public void setFailedPages(ReconstructDocumentFailedPage [] FailedPages) {
        this.FailedPages = FailedPages;
    }

    /**
     * Get <p>文档解析失败页数</p> 
     * @return FailPageNum <p>文档解析失败页数</p>
     */
    public Long getFailPageNum() {
        return this.FailPageNum;
    }

    /**
     * Set <p>文档解析失败页数</p>
     * @param FailPageNum <p>文档解析失败页数</p>
     */
    public void setFailPageNum(Long FailPageNum) {
        this.FailPageNum = FailPageNum;
    }

    /**
     * Get <p>文档解析成功页数</p> 
     * @return SuccessPageNum <p>文档解析成功页数</p>
     */
    public Long getSuccessPageNum() {
        return this.SuccessPageNum;
    }

    /**
     * Set <p>文档解析成功页数</p>
     * @param SuccessPageNum <p>文档解析成功页数</p>
     */
    public void setSuccessPageNum(Long SuccessPageNum) {
        this.SuccessPageNum = SuccessPageNum;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public ReconstructDocumentSSEResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ReconstructDocumentSSEResponse(ReconstructDocumentSSEResponse source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ResponseType != null) {
            this.ResponseType = new String(source.ResponseType);
        }
        if (source.Progress != null) {
            this.Progress = new String(source.Progress);
        }
        if (source.ProgressMessage != null) {
            this.ProgressMessage = new String(source.ProgressMessage);
        }
        if (source.DocumentRecognizeResultUrl != null) {
            this.DocumentRecognizeResultUrl = new String(source.DocumentRecognizeResultUrl);
        }
        if (source.FailedPages != null) {
            this.FailedPages = new ReconstructDocumentFailedPage[source.FailedPages.length];
            for (int i = 0; i < source.FailedPages.length; i++) {
                this.FailedPages[i] = new ReconstructDocumentFailedPage(source.FailedPages[i]);
            }
        }
        if (source.FailPageNum != null) {
            this.FailPageNum = new Long(source.FailPageNum);
        }
        if (source.SuccessPageNum != null) {
            this.SuccessPageNum = new Long(source.SuccessPageNum);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "ResponseType", this.ResponseType);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "ProgressMessage", this.ProgressMessage);
        this.setParamSimple(map, prefix + "DocumentRecognizeResultUrl", this.DocumentRecognizeResultUrl);
        this.setParamArrayObj(map, prefix + "FailedPages.", this.FailedPages);
        this.setParamSimple(map, prefix + "FailPageNum", this.FailPageNum);
        this.setParamSimple(map, prefix + "SuccessPageNum", this.SuccessPageNum);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

