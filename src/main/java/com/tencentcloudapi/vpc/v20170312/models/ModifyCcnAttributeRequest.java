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
package com.tencentcloudapi.vpc.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyCcnAttributeRequest extends AbstractModel {

    /**
    * <p>CCN实例ID。形如：ccn-f49l6u0z。</p>
    */
    @SerializedName("CcnId")
    @Expose
    private String CcnId;

    /**
    * <p>CCN名称，最大长度不能超过60个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
    */
    @SerializedName("CcnName")
    @Expose
    private String CcnName;

    /**
    * <p>CCN描述信息，最大长度不能超过100个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
    */
    @SerializedName("CcnDescription")
    @Expose
    private String CcnDescription;

    /**
    * <p>是否开启等价路由功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
    */
    @SerializedName("RouteECMPFlag")
    @Expose
    private Boolean RouteECMPFlag;

    /**
    * <p>是否开启路由重叠功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
    */
    @SerializedName("RouteOverlapFlag")
    @Expose
    private Boolean RouteOverlapFlag;

    /**
    * <p>是否开启qos功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
    */
    @SerializedName("TrafficMarkingPolicyFlag")
    @Expose
    private Boolean TrafficMarkingPolicyFlag;

    /**
    * <p>是否切换为混合计费</p>
    */
    @SerializedName("MixedBillingFlag")
    @Expose
    private Boolean MixedBillingFlag;

    /**
     * Get <p>CCN实例ID。形如：ccn-f49l6u0z。</p> 
     * @return CcnId <p>CCN实例ID。形如：ccn-f49l6u0z。</p>
     */
    public String getCcnId() {
        return this.CcnId;
    }

    /**
     * Set <p>CCN实例ID。形如：ccn-f49l6u0z。</p>
     * @param CcnId <p>CCN实例ID。形如：ccn-f49l6u0z。</p>
     */
    public void setCcnId(String CcnId) {
        this.CcnId = CcnId;
    }

    /**
     * Get <p>CCN名称，最大长度不能超过60个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p> 
     * @return CcnName <p>CCN名称，最大长度不能超过60个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     */
    public String getCcnName() {
        return this.CcnName;
    }

    /**
     * Set <p>CCN名称，最大长度不能超过60个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     * @param CcnName <p>CCN名称，最大长度不能超过60个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     */
    public void setCcnName(String CcnName) {
        this.CcnName = CcnName;
    }

    /**
     * Get <p>CCN描述信息，最大长度不能超过100个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p> 
     * @return CcnDescription <p>CCN描述信息，最大长度不能超过100个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     */
    public String getCcnDescription() {
        return this.CcnDescription;
    }

    /**
     * Set <p>CCN描述信息，最大长度不能超过100个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     * @param CcnDescription <p>CCN描述信息，最大长度不能超过100个字节，限制：CcnName和CcnDescription必须至少选择一个参数输入，否则报错。</p>
     */
    public void setCcnDescription(String CcnDescription) {
        this.CcnDescription = CcnDescription;
    }

    /**
     * Get <p>是否开启等价路由功能。<code>False</code> 不开启，<code>True</code> 开启。</p> 
     * @return RouteECMPFlag <p>是否开启等价路由功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public Boolean getRouteECMPFlag() {
        return this.RouteECMPFlag;
    }

    /**
     * Set <p>是否开启等价路由功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     * @param RouteECMPFlag <p>是否开启等价路由功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public void setRouteECMPFlag(Boolean RouteECMPFlag) {
        this.RouteECMPFlag = RouteECMPFlag;
    }

    /**
     * Get <p>是否开启路由重叠功能。<code>False</code> 不开启，<code>True</code> 开启。</p> 
     * @return RouteOverlapFlag <p>是否开启路由重叠功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public Boolean getRouteOverlapFlag() {
        return this.RouteOverlapFlag;
    }

    /**
     * Set <p>是否开启路由重叠功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     * @param RouteOverlapFlag <p>是否开启路由重叠功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public void setRouteOverlapFlag(Boolean RouteOverlapFlag) {
        this.RouteOverlapFlag = RouteOverlapFlag;
    }

    /**
     * Get <p>是否开启qos功能。<code>False</code> 不开启，<code>True</code> 开启。</p> 
     * @return TrafficMarkingPolicyFlag <p>是否开启qos功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public Boolean getTrafficMarkingPolicyFlag() {
        return this.TrafficMarkingPolicyFlag;
    }

    /**
     * Set <p>是否开启qos功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     * @param TrafficMarkingPolicyFlag <p>是否开启qos功能。<code>False</code> 不开启，<code>True</code> 开启。</p>
     */
    public void setTrafficMarkingPolicyFlag(Boolean TrafficMarkingPolicyFlag) {
        this.TrafficMarkingPolicyFlag = TrafficMarkingPolicyFlag;
    }

    /**
     * Get <p>是否切换为混合计费</p> 
     * @return MixedBillingFlag <p>是否切换为混合计费</p>
     */
    public Boolean getMixedBillingFlag() {
        return this.MixedBillingFlag;
    }

    /**
     * Set <p>是否切换为混合计费</p>
     * @param MixedBillingFlag <p>是否切换为混合计费</p>
     */
    public void setMixedBillingFlag(Boolean MixedBillingFlag) {
        this.MixedBillingFlag = MixedBillingFlag;
    }

    public ModifyCcnAttributeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCcnAttributeRequest(ModifyCcnAttributeRequest source) {
        if (source.CcnId != null) {
            this.CcnId = new String(source.CcnId);
        }
        if (source.CcnName != null) {
            this.CcnName = new String(source.CcnName);
        }
        if (source.CcnDescription != null) {
            this.CcnDescription = new String(source.CcnDescription);
        }
        if (source.RouteECMPFlag != null) {
            this.RouteECMPFlag = new Boolean(source.RouteECMPFlag);
        }
        if (source.RouteOverlapFlag != null) {
            this.RouteOverlapFlag = new Boolean(source.RouteOverlapFlag);
        }
        if (source.TrafficMarkingPolicyFlag != null) {
            this.TrafficMarkingPolicyFlag = new Boolean(source.TrafficMarkingPolicyFlag);
        }
        if (source.MixedBillingFlag != null) {
            this.MixedBillingFlag = new Boolean(source.MixedBillingFlag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CcnId", this.CcnId);
        this.setParamSimple(map, prefix + "CcnName", this.CcnName);
        this.setParamSimple(map, prefix + "CcnDescription", this.CcnDescription);
        this.setParamSimple(map, prefix + "RouteECMPFlag", this.RouteECMPFlag);
        this.setParamSimple(map, prefix + "RouteOverlapFlag", this.RouteOverlapFlag);
        this.setParamSimple(map, prefix + "TrafficMarkingPolicyFlag", this.TrafficMarkingPolicyFlag);
        this.setParamSimple(map, prefix + "MixedBillingFlag", this.MixedBillingFlag);

    }
}

