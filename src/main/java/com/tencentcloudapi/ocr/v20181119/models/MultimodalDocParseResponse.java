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

public class MultimodalDocParseResponse extends AbstractModel {

    /**
    * <p>结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含*.md、*.json以及images文件夹。</p>
    */
    @SerializedName("ResultUrl")
    @Expose
    private String ResultUrl;

    /**
    * <p>解析失败的页码列表。</p>
    */
    @SerializedName("FailedPages")
    @Expose
    private ReconstructDocumentFailedPage [] FailedPages;

    /**
    * <p>解析成功页数。</p>
    */
    @SerializedName("SuccessPageNum")
    @Expose
    private Long SuccessPageNum;

    /**
    * <p>解析失败页数。</p>
    */
    @SerializedName("FailPageNum")
    @Expose
    private Long FailPageNum;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含*.md、*.json以及images文件夹。</p> 
     * @return ResultUrl <p>结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含*.md、*.json以及images文件夹。</p>
     */
    public String getResultUrl() {
        return this.ResultUrl;
    }

    /**
     * Set <p>结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含*.md、*.json以及images文件夹。</p>
     * @param ResultUrl <p>结果的临时下载地址。文件类型为zip压缩包，下载链接有效期30分钟。压缩包内包含*.md、*.json以及images文件夹。</p>
     */
    public void setResultUrl(String ResultUrl) {
        this.ResultUrl = ResultUrl;
    }

    /**
     * Get <p>解析失败的页码列表。</p> 
     * @return FailedPages <p>解析失败的页码列表。</p>
     */
    public ReconstructDocumentFailedPage [] getFailedPages() {
        return this.FailedPages;
    }

    /**
     * Set <p>解析失败的页码列表。</p>
     * @param FailedPages <p>解析失败的页码列表。</p>
     */
    public void setFailedPages(ReconstructDocumentFailedPage [] FailedPages) {
        this.FailedPages = FailedPages;
    }

    /**
     * Get <p>解析成功页数。</p> 
     * @return SuccessPageNum <p>解析成功页数。</p>
     */
    public Long getSuccessPageNum() {
        return this.SuccessPageNum;
    }

    /**
     * Set <p>解析成功页数。</p>
     * @param SuccessPageNum <p>解析成功页数。</p>
     */
    public void setSuccessPageNum(Long SuccessPageNum) {
        this.SuccessPageNum = SuccessPageNum;
    }

    /**
     * Get <p>解析失败页数。</p> 
     * @return FailPageNum <p>解析失败页数。</p>
     */
    public Long getFailPageNum() {
        return this.FailPageNum;
    }

    /**
     * Set <p>解析失败页数。</p>
     * @param FailPageNum <p>解析失败页数。</p>
     */
    public void setFailPageNum(Long FailPageNum) {
        this.FailPageNum = FailPageNum;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public MultimodalDocParseResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MultimodalDocParseResponse(MultimodalDocParseResponse source) {
        if (source.ResultUrl != null) {
            this.ResultUrl = new String(source.ResultUrl);
        }
        if (source.FailedPages != null) {
            this.FailedPages = new ReconstructDocumentFailedPage[source.FailedPages.length];
            for (int i = 0; i < source.FailedPages.length; i++) {
                this.FailedPages[i] = new ReconstructDocumentFailedPage(source.FailedPages[i]);
            }
        }
        if (source.SuccessPageNum != null) {
            this.SuccessPageNum = new Long(source.SuccessPageNum);
        }
        if (source.FailPageNum != null) {
            this.FailPageNum = new Long(source.FailPageNum);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResultUrl", this.ResultUrl);
        this.setParamArrayObj(map, prefix + "FailedPages.", this.FailedPages);
        this.setParamSimple(map, prefix + "SuccessPageNum", this.SuccessPageNum);
        this.setParamSimple(map, prefix + "FailPageNum", this.FailPageNum);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

