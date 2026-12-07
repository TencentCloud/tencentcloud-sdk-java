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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeConfigCheckRulesResponse extends AbstractModel {

    /**
    * <p>风险规则数量</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>风险规则列表</p>
    */
    @SerializedName("RuleList")
    @Expose
    private RiskRuleInfo [] RuleList;

    /**
    * <p>云厂商类型选项</p>
    */
    @SerializedName("ProviderList")
    @Expose
    private AttributeOptionSet [] ProviderList;

    /**
    * <p>风险等级类型选项</p>
    */
    @SerializedName("RiskLevelList")
    @Expose
    private AttributeOptionSet [] RiskLevelList;

    /**
    * <p>处置分类选项</p>
    */
    @SerializedName("DispositionTypeList")
    @Expose
    private AttributeOptionSet [] DispositionTypeList;

    /**
    * <p>检查类型选项</p>
    */
    @SerializedName("CheckTypeList")
    @Expose
    private AttributeOptionSet [] CheckTypeList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>风险规则数量</p> 
     * @return TotalCount <p>风险规则数量</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>风险规则数量</p>
     * @param TotalCount <p>风险规则数量</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>风险规则列表</p> 
     * @return RuleList <p>风险规则列表</p>
     */
    public RiskRuleInfo [] getRuleList() {
        return this.RuleList;
    }

    /**
     * Set <p>风险规则列表</p>
     * @param RuleList <p>风险规则列表</p>
     */
    public void setRuleList(RiskRuleInfo [] RuleList) {
        this.RuleList = RuleList;
    }

    /**
     * Get <p>云厂商类型选项</p> 
     * @return ProviderList <p>云厂商类型选项</p>
     */
    public AttributeOptionSet [] getProviderList() {
        return this.ProviderList;
    }

    /**
     * Set <p>云厂商类型选项</p>
     * @param ProviderList <p>云厂商类型选项</p>
     */
    public void setProviderList(AttributeOptionSet [] ProviderList) {
        this.ProviderList = ProviderList;
    }

    /**
     * Get <p>风险等级类型选项</p> 
     * @return RiskLevelList <p>风险等级类型选项</p>
     */
    public AttributeOptionSet [] getRiskLevelList() {
        return this.RiskLevelList;
    }

    /**
     * Set <p>风险等级类型选项</p>
     * @param RiskLevelList <p>风险等级类型选项</p>
     */
    public void setRiskLevelList(AttributeOptionSet [] RiskLevelList) {
        this.RiskLevelList = RiskLevelList;
    }

    /**
     * Get <p>处置分类选项</p> 
     * @return DispositionTypeList <p>处置分类选项</p>
     */
    public AttributeOptionSet [] getDispositionTypeList() {
        return this.DispositionTypeList;
    }

    /**
     * Set <p>处置分类选项</p>
     * @param DispositionTypeList <p>处置分类选项</p>
     */
    public void setDispositionTypeList(AttributeOptionSet [] DispositionTypeList) {
        this.DispositionTypeList = DispositionTypeList;
    }

    /**
     * Get <p>检查类型选项</p> 
     * @return CheckTypeList <p>检查类型选项</p>
     */
    public AttributeOptionSet [] getCheckTypeList() {
        return this.CheckTypeList;
    }

    /**
     * Set <p>检查类型选项</p>
     * @param CheckTypeList <p>检查类型选项</p>
     */
    public void setCheckTypeList(AttributeOptionSet [] CheckTypeList) {
        this.CheckTypeList = CheckTypeList;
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

    public DescribeConfigCheckRulesResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeConfigCheckRulesResponse(DescribeConfigCheckRulesResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.RuleList != null) {
            this.RuleList = new RiskRuleInfo[source.RuleList.length];
            for (int i = 0; i < source.RuleList.length; i++) {
                this.RuleList[i] = new RiskRuleInfo(source.RuleList[i]);
            }
        }
        if (source.ProviderList != null) {
            this.ProviderList = new AttributeOptionSet[source.ProviderList.length];
            for (int i = 0; i < source.ProviderList.length; i++) {
                this.ProviderList[i] = new AttributeOptionSet(source.ProviderList[i]);
            }
        }
        if (source.RiskLevelList != null) {
            this.RiskLevelList = new AttributeOptionSet[source.RiskLevelList.length];
            for (int i = 0; i < source.RiskLevelList.length; i++) {
                this.RiskLevelList[i] = new AttributeOptionSet(source.RiskLevelList[i]);
            }
        }
        if (source.DispositionTypeList != null) {
            this.DispositionTypeList = new AttributeOptionSet[source.DispositionTypeList.length];
            for (int i = 0; i < source.DispositionTypeList.length; i++) {
                this.DispositionTypeList[i] = new AttributeOptionSet(source.DispositionTypeList[i]);
            }
        }
        if (source.CheckTypeList != null) {
            this.CheckTypeList = new AttributeOptionSet[source.CheckTypeList.length];
            for (int i = 0; i < source.CheckTypeList.length; i++) {
                this.CheckTypeList[i] = new AttributeOptionSet(source.CheckTypeList[i]);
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
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "RuleList.", this.RuleList);
        this.setParamArrayObj(map, prefix + "ProviderList.", this.ProviderList);
        this.setParamArrayObj(map, prefix + "RiskLevelList.", this.RiskLevelList);
        this.setParamArrayObj(map, prefix + "DispositionTypeList.", this.DispositionTypeList);
        this.setParamArrayObj(map, prefix + "CheckTypeList.", this.CheckTypeList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

