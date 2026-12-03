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
package com.tencentcloudapi.tdmysql.v20211122.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribePasswordComplexityResponse extends AbstractModel {

    /**
    * <p>实例id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>是否开启密码复杂度</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>大写和小写字符的最小长度</p>
    */
    @SerializedName("MixedCaseCount")
    @Expose
    private Long MixedCaseCount;

    /**
    * <p>数字字符的最小长度</p>
    */
    @SerializedName("NumberCount")
    @Expose
    private Long NumberCount;

    /**
    * <p>特殊字符的最小长度</p>
    */
    @SerializedName("SpecialCharCount")
    @Expose
    private Long SpecialCharCount;

    /**
    * <p>密码的最小长度</p>
    */
    @SerializedName("Length")
    @Expose
    private Long Length;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>实例id</p> 
     * @return InstanceId <p>实例id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例id</p>
     * @param InstanceId <p>实例id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>是否开启密码复杂度</p> 
     * @return Enable <p>是否开启密码复杂度</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否开启密码复杂度</p>
     * @param Enable <p>是否开启密码复杂度</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>大写和小写字符的最小长度</p> 
     * @return MixedCaseCount <p>大写和小写字符的最小长度</p>
     */
    public Long getMixedCaseCount() {
        return this.MixedCaseCount;
    }

    /**
     * Set <p>大写和小写字符的最小长度</p>
     * @param MixedCaseCount <p>大写和小写字符的最小长度</p>
     */
    public void setMixedCaseCount(Long MixedCaseCount) {
        this.MixedCaseCount = MixedCaseCount;
    }

    /**
     * Get <p>数字字符的最小长度</p> 
     * @return NumberCount <p>数字字符的最小长度</p>
     */
    public Long getNumberCount() {
        return this.NumberCount;
    }

    /**
     * Set <p>数字字符的最小长度</p>
     * @param NumberCount <p>数字字符的最小长度</p>
     */
    public void setNumberCount(Long NumberCount) {
        this.NumberCount = NumberCount;
    }

    /**
     * Get <p>特殊字符的最小长度</p> 
     * @return SpecialCharCount <p>特殊字符的最小长度</p>
     */
    public Long getSpecialCharCount() {
        return this.SpecialCharCount;
    }

    /**
     * Set <p>特殊字符的最小长度</p>
     * @param SpecialCharCount <p>特殊字符的最小长度</p>
     */
    public void setSpecialCharCount(Long SpecialCharCount) {
        this.SpecialCharCount = SpecialCharCount;
    }

    /**
     * Get <p>密码的最小长度</p> 
     * @return Length <p>密码的最小长度</p>
     */
    public Long getLength() {
        return this.Length;
    }

    /**
     * Set <p>密码的最小长度</p>
     * @param Length <p>密码的最小长度</p>
     */
    public void setLength(Long Length) {
        this.Length = Length;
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

    public DescribePasswordComplexityResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePasswordComplexityResponse(DescribePasswordComplexityResponse source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.MixedCaseCount != null) {
            this.MixedCaseCount = new Long(source.MixedCaseCount);
        }
        if (source.NumberCount != null) {
            this.NumberCount = new Long(source.NumberCount);
        }
        if (source.SpecialCharCount != null) {
            this.SpecialCharCount = new Long(source.SpecialCharCount);
        }
        if (source.Length != null) {
            this.Length = new Long(source.Length);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "MixedCaseCount", this.MixedCaseCount);
        this.setParamSimple(map, prefix + "NumberCount", this.NumberCount);
        this.setParamSimple(map, prefix + "SpecialCharCount", this.SpecialCharCount);
        this.setParamSimple(map, prefix + "Length", this.Length);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

