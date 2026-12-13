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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRotationDetailResponse extends AbstractModel {

    /**
    * <p>是否允许轮转，true表示开启轮转，false表示禁止轮转。</p>
    */
    @SerializedName("EnableRotation")
    @Expose
    private Boolean EnableRotation;

    /**
    * <p>凭据配置的轮转周期。云产品凭据和访问密钥凭据以天为单位。</p>
    */
    @SerializedName("Frequency")
    @Expose
    private Long Frequency;

    /**
    * <p>最近一次轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
    */
    @SerializedName("LatestRotateTime")
    @Expose
    private String LatestRotateTime;

    /**
    * <p>下一次开始轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
    */
    @SerializedName("NextRotateBeginTime")
    @Expose
    private String NextRotateBeginTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>是否允许轮转，true表示开启轮转，false表示禁止轮转。</p> 
     * @return EnableRotation <p>是否允许轮转，true表示开启轮转，false表示禁止轮转。</p>
     */
    public Boolean getEnableRotation() {
        return this.EnableRotation;
    }

    /**
     * Set <p>是否允许轮转，true表示开启轮转，false表示禁止轮转。</p>
     * @param EnableRotation <p>是否允许轮转，true表示开启轮转，false表示禁止轮转。</p>
     */
    public void setEnableRotation(Boolean EnableRotation) {
        this.EnableRotation = EnableRotation;
    }

    /**
     * Get <p>凭据配置的轮转周期。云产品凭据和访问密钥凭据以天为单位。</p> 
     * @return Frequency <p>凭据配置的轮转周期。云产品凭据和访问密钥凭据以天为单位。</p>
     */
    public Long getFrequency() {
        return this.Frequency;
    }

    /**
     * Set <p>凭据配置的轮转周期。云产品凭据和访问密钥凭据以天为单位。</p>
     * @param Frequency <p>凭据配置的轮转周期。云产品凭据和访问密钥凭据以天为单位。</p>
     */
    public void setFrequency(Long Frequency) {
        this.Frequency = Frequency;
    }

    /**
     * Get <p>最近一次轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p> 
     * @return LatestRotateTime <p>最近一次轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     */
    public String getLatestRotateTime() {
        return this.LatestRotateTime;
    }

    /**
     * Set <p>最近一次轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     * @param LatestRotateTime <p>最近一次轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     */
    public void setLatestRotateTime(String LatestRotateTime) {
        this.LatestRotateTime = LatestRotateTime;
    }

    /**
     * Get <p>下一次开始轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p> 
     * @return NextRotateBeginTime <p>下一次开始轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     */
    public String getNextRotateBeginTime() {
        return this.NextRotateBeginTime;
    }

    /**
     * Set <p>下一次开始轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     * @param NextRotateBeginTime <p>下一次开始轮转的时间，显式可见的时间字符串，格式 2006-01-02 15:04:05。</p>
     */
    public void setNextRotateBeginTime(String NextRotateBeginTime) {
        this.NextRotateBeginTime = NextRotateBeginTime;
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

    public DescribeRotationDetailResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRotationDetailResponse(DescribeRotationDetailResponse source) {
        if (source.EnableRotation != null) {
            this.EnableRotation = new Boolean(source.EnableRotation);
        }
        if (source.Frequency != null) {
            this.Frequency = new Long(source.Frequency);
        }
        if (source.LatestRotateTime != null) {
            this.LatestRotateTime = new String(source.LatestRotateTime);
        }
        if (source.NextRotateBeginTime != null) {
            this.NextRotateBeginTime = new String(source.NextRotateBeginTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnableRotation", this.EnableRotation);
        this.setParamSimple(map, prefix + "Frequency", this.Frequency);
        this.setParamSimple(map, prefix + "LatestRotateTime", this.LatestRotateTime);
        this.setParamSimple(map, prefix + "NextRotateBeginTime", this.NextRotateBeginTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

