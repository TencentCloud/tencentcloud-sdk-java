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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeSkillSecScanResultResponse extends AbstractModel {

    /**
    * <p>总体检测结论。</p><p>枚举值：</p><ul><li>0：未知</li><li>1：命中违规</li><li>2：无违规</li></ul>
    */
    @SerializedName("ResultCode")
    @Expose
    private Long ResultCode;

    /**
    * <p>废弃，请使用AppSecResult字段</p>
    */
    @SerializedName("Data")
    @Expose
    private SkillScanQueryData Data;

    /**
    * <p>应用安全检测结果</p>
    */
    @SerializedName("AppSecResult")
    @Expose
    private SkillAppSecResult AppSecResult;

    /**
    * <p>内容安全检测结果</p>
    */
    @SerializedName("ContentSecResult")
    @Expose
    private SkillContentSecResult ContentSecResult;

    /**
    * <p>链接推广检测结果</p>
    */
    @SerializedName("LinkSecResult")
    @Expose
    private SkillLinkSecResult [] LinkSecResult;

    /**
    * <p>病毒识别检测结果</p>
    */
    @SerializedName("VirusDetectionResult")
    @Expose
    private SkillVirusDetectionResult [] VirusDetectionResult;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>总体检测结论。</p><p>枚举值：</p><ul><li>0：未知</li><li>1：命中违规</li><li>2：无违规</li></ul> 
     * @return ResultCode <p>总体检测结论。</p><p>枚举值：</p><ul><li>0：未知</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public Long getResultCode() {
        return this.ResultCode;
    }

    /**
     * Set <p>总体检测结论。</p><p>枚举值：</p><ul><li>0：未知</li><li>1：命中违规</li><li>2：无违规</li></ul>
     * @param ResultCode <p>总体检测结论。</p><p>枚举值：</p><ul><li>0：未知</li><li>1：命中违规</li><li>2：无违规</li></ul>
     */
    public void setResultCode(Long ResultCode) {
        this.ResultCode = ResultCode;
    }

    /**
     * Get <p>废弃，请使用AppSecResult字段</p> 
     * @return Data <p>废弃，请使用AppSecResult字段</p>
     */
    public SkillScanQueryData getData() {
        return this.Data;
    }

    /**
     * Set <p>废弃，请使用AppSecResult字段</p>
     * @param Data <p>废弃，请使用AppSecResult字段</p>
     */
    public void setData(SkillScanQueryData Data) {
        this.Data = Data;
    }

    /**
     * Get <p>应用安全检测结果</p> 
     * @return AppSecResult <p>应用安全检测结果</p>
     */
    public SkillAppSecResult getAppSecResult() {
        return this.AppSecResult;
    }

    /**
     * Set <p>应用安全检测结果</p>
     * @param AppSecResult <p>应用安全检测结果</p>
     */
    public void setAppSecResult(SkillAppSecResult AppSecResult) {
        this.AppSecResult = AppSecResult;
    }

    /**
     * Get <p>内容安全检测结果</p> 
     * @return ContentSecResult <p>内容安全检测结果</p>
     */
    public SkillContentSecResult getContentSecResult() {
        return this.ContentSecResult;
    }

    /**
     * Set <p>内容安全检测结果</p>
     * @param ContentSecResult <p>内容安全检测结果</p>
     */
    public void setContentSecResult(SkillContentSecResult ContentSecResult) {
        this.ContentSecResult = ContentSecResult;
    }

    /**
     * Get <p>链接推广检测结果</p> 
     * @return LinkSecResult <p>链接推广检测结果</p>
     */
    public SkillLinkSecResult [] getLinkSecResult() {
        return this.LinkSecResult;
    }

    /**
     * Set <p>链接推广检测结果</p>
     * @param LinkSecResult <p>链接推广检测结果</p>
     */
    public void setLinkSecResult(SkillLinkSecResult [] LinkSecResult) {
        this.LinkSecResult = LinkSecResult;
    }

    /**
     * Get <p>病毒识别检测结果</p> 
     * @return VirusDetectionResult <p>病毒识别检测结果</p>
     */
    public SkillVirusDetectionResult [] getVirusDetectionResult() {
        return this.VirusDetectionResult;
    }

    /**
     * Set <p>病毒识别检测结果</p>
     * @param VirusDetectionResult <p>病毒识别检测结果</p>
     */
    public void setVirusDetectionResult(SkillVirusDetectionResult [] VirusDetectionResult) {
        this.VirusDetectionResult = VirusDetectionResult;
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

    public DescribeSkillSecScanResultResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSkillSecScanResultResponse(DescribeSkillSecScanResultResponse source) {
        if (source.ResultCode != null) {
            this.ResultCode = new Long(source.ResultCode);
        }
        if (source.Data != null) {
            this.Data = new SkillScanQueryData(source.Data);
        }
        if (source.AppSecResult != null) {
            this.AppSecResult = new SkillAppSecResult(source.AppSecResult);
        }
        if (source.ContentSecResult != null) {
            this.ContentSecResult = new SkillContentSecResult(source.ContentSecResult);
        }
        if (source.LinkSecResult != null) {
            this.LinkSecResult = new SkillLinkSecResult[source.LinkSecResult.length];
            for (int i = 0; i < source.LinkSecResult.length; i++) {
                this.LinkSecResult[i] = new SkillLinkSecResult(source.LinkSecResult[i]);
            }
        }
        if (source.VirusDetectionResult != null) {
            this.VirusDetectionResult = new SkillVirusDetectionResult[source.VirusDetectionResult.length];
            for (int i = 0; i < source.VirusDetectionResult.length; i++) {
                this.VirusDetectionResult[i] = new SkillVirusDetectionResult(source.VirusDetectionResult[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResultCode", this.ResultCode);
        this.setParamObj(map, prefix + "Data.", this.Data);
        this.setParamObj(map, prefix + "AppSecResult.", this.AppSecResult);
        this.setParamObj(map, prefix + "ContentSecResult.", this.ContentSecResult);
        this.setParamArrayObj(map, prefix + "LinkSecResult.", this.LinkSecResult);
        this.setParamArrayObj(map, prefix + "VirusDetectionResult.", this.VirusDetectionResult);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

