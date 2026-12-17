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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeTokenPlanResponse extends AbstractModel {

    /**
    * <p>套餐 ID。</p>
    */
    @SerializedName("TeamId")
    @Expose
    private String TeamId;

    /**
    * <p>套餐名称。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>主账号 APP ID。</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>主账号 UIN。</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>状态。取值：enable（启用）、disable（停用）。</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>关停原因。取值：取值：NORMAL（套餐正常）、ISOLATED（隔离/欠费）、FROZEN（冻结）、EXHAUSTED（额度耗尽）、DESTROYED（已销毁）。</p>
    */
    @SerializedName("StopReason")
    @Expose
    private String StopReason;

    /**
    * <p>可创建APIKey 上限。</p>
    */
    @SerializedName("ApiKeyMax")
    @Expose
    private Long ApiKeyMax;

    /**
    * <p>云计费预付费资源包 ID。</p>
    */
    @SerializedName("PrepayResourceID")
    @Expose
    private String PrepayResourceID;

    /**
    * <p>创建人，子账号创建的套餐将展示子账号UIN。</p>
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * <p>创建时间。</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>更新时间。</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>套餐包基本信息</p>
    */
    @SerializedName("PackageInfo")
    @Expose
    private TokenPlanPackageInfo PackageInfo;

    /**
    * <p>自动续费标识。取值：0（手动续费）、1（自动续费）、2（明确不自动续费）。未绑定预付费资源时不返回。</p>
    */
    @SerializedName("AutoRenewFlag")
    @Expose
    private Long AutoRenewFlag;

    /**
    * <p>降配预检信息</p>
    */
    @SerializedName("DowngradeSpec")
    @Expose
    private TokenPlanDowngradeSpec DowngradeSpec;

    /**
    * <p>当前已创建的 API Key 数量</p>
    */
    @SerializedName("ApiKeyCount")
    @Expose
    private Long ApiKeyCount;

    /**
    * <p>当前周期 Token 用量明细</p>
    */
    @SerializedName("TokenSummary")
    @Expose
    private TokenSummary TokenSummary;

    /**
    * <p>套餐类型。取值：enterprise（企业版专业套餐）、enterprise-auto（企业版轻享套餐）</p>
    */
    @SerializedName("ProductType")
    @Expose
    private String ProductType;

    /**
    * <p>套餐规格规则状态。取值：locked（已锁定，用 SpecChargeMin／SpecChargeStep 选档）、legacy（未记录规则，沿用账号配置）、error（读取失败，不得回退账号配置）。</p><p>枚举值：</p><ul><li>locked： 已锁定，用 SpecChargeMin／SpecChargeStep 选档</li><li>legacy： 未记录规则，沿用账号配置</li><li>error： 读取失败，不得回退账号配置</li></ul>
    */
    @SerializedName("SpecRuleStatus")
    @Expose
    private String SpecRuleStatus;

    /**
    * <p>套餐购买时可锁定的最低规格，即该套餐可购买的最低积分额度。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
    */
    @SerializedName("SpecChargeMin")
    @Expose
    private Long SpecChargeMin;

    /**
    * <p>套餐购买时刻锁定的递增步长，即相邻两个合法档位之间的积分差值。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
    */
    @SerializedName("SpecChargeStep")
    @Expose
    private Long SpecChargeStep;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>套餐 ID。</p> 
     * @return TeamId <p>套餐 ID。</p>
     */
    public String getTeamId() {
        return this.TeamId;
    }

    /**
     * Set <p>套餐 ID。</p>
     * @param TeamId <p>套餐 ID。</p>
     */
    public void setTeamId(String TeamId) {
        this.TeamId = TeamId;
    }

    /**
     * Get <p>套餐名称。</p> 
     * @return Name <p>套餐名称。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>套餐名称。</p>
     * @param Name <p>套餐名称。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>主账号 APP ID。</p> 
     * @return AppId <p>主账号 APP ID。</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>主账号 APP ID。</p>
     * @param AppId <p>主账号 APP ID。</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>主账号 UIN。</p> 
     * @return Uin <p>主账号 UIN。</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>主账号 UIN。</p>
     * @param Uin <p>主账号 UIN。</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>状态。取值：enable（启用）、disable（停用）。</p> 
     * @return Status <p>状态。取值：enable（启用）、disable（停用）。</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态。取值：enable（启用）、disable（停用）。</p>
     * @param Status <p>状态。取值：enable（启用）、disable（停用）。</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>关停原因。取值：取值：NORMAL（套餐正常）、ISOLATED（隔离/欠费）、FROZEN（冻结）、EXHAUSTED（额度耗尽）、DESTROYED（已销毁）。</p> 
     * @return StopReason <p>关停原因。取值：取值：NORMAL（套餐正常）、ISOLATED（隔离/欠费）、FROZEN（冻结）、EXHAUSTED（额度耗尽）、DESTROYED（已销毁）。</p>
     */
    public String getStopReason() {
        return this.StopReason;
    }

    /**
     * Set <p>关停原因。取值：取值：NORMAL（套餐正常）、ISOLATED（隔离/欠费）、FROZEN（冻结）、EXHAUSTED（额度耗尽）、DESTROYED（已销毁）。</p>
     * @param StopReason <p>关停原因。取值：取值：NORMAL（套餐正常）、ISOLATED（隔离/欠费）、FROZEN（冻结）、EXHAUSTED（额度耗尽）、DESTROYED（已销毁）。</p>
     */
    public void setStopReason(String StopReason) {
        this.StopReason = StopReason;
    }

    /**
     * Get <p>可创建APIKey 上限。</p> 
     * @return ApiKeyMax <p>可创建APIKey 上限。</p>
     */
    public Long getApiKeyMax() {
        return this.ApiKeyMax;
    }

    /**
     * Set <p>可创建APIKey 上限。</p>
     * @param ApiKeyMax <p>可创建APIKey 上限。</p>
     */
    public void setApiKeyMax(Long ApiKeyMax) {
        this.ApiKeyMax = ApiKeyMax;
    }

    /**
     * Get <p>云计费预付费资源包 ID。</p> 
     * @return PrepayResourceID <p>云计费预付费资源包 ID。</p>
     */
    public String getPrepayResourceID() {
        return this.PrepayResourceID;
    }

    /**
     * Set <p>云计费预付费资源包 ID。</p>
     * @param PrepayResourceID <p>云计费预付费资源包 ID。</p>
     */
    public void setPrepayResourceID(String PrepayResourceID) {
        this.PrepayResourceID = PrepayResourceID;
    }

    /**
     * Get <p>创建人，子账号创建的套餐将展示子账号UIN。</p> 
     * @return Creator <p>创建人，子账号创建的套餐将展示子账号UIN。</p>
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set <p>创建人，子账号创建的套餐将展示子账号UIN。</p>
     * @param Creator <p>创建人，子账号创建的套餐将展示子账号UIN。</p>
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get <p>创建时间。</p> 
     * @return CreatedAt <p>创建时间。</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>创建时间。</p>
     * @param CreatedAt <p>创建时间。</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>更新时间。</p> 
     * @return UpdatedAt <p>更新时间。</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>更新时间。</p>
     * @param UpdatedAt <p>更新时间。</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>套餐包基本信息</p> 
     * @return PackageInfo <p>套餐包基本信息</p>
     */
    public TokenPlanPackageInfo getPackageInfo() {
        return this.PackageInfo;
    }

    /**
     * Set <p>套餐包基本信息</p>
     * @param PackageInfo <p>套餐包基本信息</p>
     */
    public void setPackageInfo(TokenPlanPackageInfo PackageInfo) {
        this.PackageInfo = PackageInfo;
    }

    /**
     * Get <p>自动续费标识。取值：0（手动续费）、1（自动续费）、2（明确不自动续费）。未绑定预付费资源时不返回。</p> 
     * @return AutoRenewFlag <p>自动续费标识。取值：0（手动续费）、1（自动续费）、2（明确不自动续费）。未绑定预付费资源时不返回。</p>
     */
    public Long getAutoRenewFlag() {
        return this.AutoRenewFlag;
    }

    /**
     * Set <p>自动续费标识。取值：0（手动续费）、1（自动续费）、2（明确不自动续费）。未绑定预付费资源时不返回。</p>
     * @param AutoRenewFlag <p>自动续费标识。取值：0（手动续费）、1（自动续费）、2（明确不自动续费）。未绑定预付费资源时不返回。</p>
     */
    public void setAutoRenewFlag(Long AutoRenewFlag) {
        this.AutoRenewFlag = AutoRenewFlag;
    }

    /**
     * Get <p>降配预检信息</p> 
     * @return DowngradeSpec <p>降配预检信息</p>
     */
    public TokenPlanDowngradeSpec getDowngradeSpec() {
        return this.DowngradeSpec;
    }

    /**
     * Set <p>降配预检信息</p>
     * @param DowngradeSpec <p>降配预检信息</p>
     */
    public void setDowngradeSpec(TokenPlanDowngradeSpec DowngradeSpec) {
        this.DowngradeSpec = DowngradeSpec;
    }

    /**
     * Get <p>当前已创建的 API Key 数量</p> 
     * @return ApiKeyCount <p>当前已创建的 API Key 数量</p>
     */
    public Long getApiKeyCount() {
        return this.ApiKeyCount;
    }

    /**
     * Set <p>当前已创建的 API Key 数量</p>
     * @param ApiKeyCount <p>当前已创建的 API Key 数量</p>
     */
    public void setApiKeyCount(Long ApiKeyCount) {
        this.ApiKeyCount = ApiKeyCount;
    }

    /**
     * Get <p>当前周期 Token 用量明细</p> 
     * @return TokenSummary <p>当前周期 Token 用量明细</p>
     */
    public TokenSummary getTokenSummary() {
        return this.TokenSummary;
    }

    /**
     * Set <p>当前周期 Token 用量明细</p>
     * @param TokenSummary <p>当前周期 Token 用量明细</p>
     */
    public void setTokenSummary(TokenSummary TokenSummary) {
        this.TokenSummary = TokenSummary;
    }

    /**
     * Get <p>套餐类型。取值：enterprise（企业版专业套餐）、enterprise-auto（企业版轻享套餐）</p> 
     * @return ProductType <p>套餐类型。取值：enterprise（企业版专业套餐）、enterprise-auto（企业版轻享套餐）</p>
     */
    public String getProductType() {
        return this.ProductType;
    }

    /**
     * Set <p>套餐类型。取值：enterprise（企业版专业套餐）、enterprise-auto（企业版轻享套餐）</p>
     * @param ProductType <p>套餐类型。取值：enterprise（企业版专业套餐）、enterprise-auto（企业版轻享套餐）</p>
     */
    public void setProductType(String ProductType) {
        this.ProductType = ProductType;
    }

    /**
     * Get <p>套餐规格规则状态。取值：locked（已锁定，用 SpecChargeMin／SpecChargeStep 选档）、legacy（未记录规则，沿用账号配置）、error（读取失败，不得回退账号配置）。</p><p>枚举值：</p><ul><li>locked： 已锁定，用 SpecChargeMin／SpecChargeStep 选档</li><li>legacy： 未记录规则，沿用账号配置</li><li>error： 读取失败，不得回退账号配置</li></ul> 
     * @return SpecRuleStatus <p>套餐规格规则状态。取值：locked（已锁定，用 SpecChargeMin／SpecChargeStep 选档）、legacy（未记录规则，沿用账号配置）、error（读取失败，不得回退账号配置）。</p><p>枚举值：</p><ul><li>locked： 已锁定，用 SpecChargeMin／SpecChargeStep 选档</li><li>legacy： 未记录规则，沿用账号配置</li><li>error： 读取失败，不得回退账号配置</li></ul>
     */
    public String getSpecRuleStatus() {
        return this.SpecRuleStatus;
    }

    /**
     * Set <p>套餐规格规则状态。取值：locked（已锁定，用 SpecChargeMin／SpecChargeStep 选档）、legacy（未记录规则，沿用账号配置）、error（读取失败，不得回退账号配置）。</p><p>枚举值：</p><ul><li>locked： 已锁定，用 SpecChargeMin／SpecChargeStep 选档</li><li>legacy： 未记录规则，沿用账号配置</li><li>error： 读取失败，不得回退账号配置</li></ul>
     * @param SpecRuleStatus <p>套餐规格规则状态。取值：locked（已锁定，用 SpecChargeMin／SpecChargeStep 选档）、legacy（未记录规则，沿用账号配置）、error（读取失败，不得回退账号配置）。</p><p>枚举值：</p><ul><li>locked： 已锁定，用 SpecChargeMin／SpecChargeStep 选档</li><li>legacy： 未记录规则，沿用账号配置</li><li>error： 读取失败，不得回退账号配置</li></ul>
     */
    public void setSpecRuleStatus(String SpecRuleStatus) {
        this.SpecRuleStatus = SpecRuleStatus;
    }

    /**
     * Get <p>套餐购买时可锁定的最低规格，即该套餐可购买的最低积分额度。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p> 
     * @return SpecChargeMin <p>套餐购买时可锁定的最低规格，即该套餐可购买的最低积分额度。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     */
    public Long getSpecChargeMin() {
        return this.SpecChargeMin;
    }

    /**
     * Set <p>套餐购买时可锁定的最低规格，即该套餐可购买的最低积分额度。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     * @param SpecChargeMin <p>套餐购买时可锁定的最低规格，即该套餐可购买的最低积分额度。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     */
    public void setSpecChargeMin(Long SpecChargeMin) {
        this.SpecChargeMin = SpecChargeMin;
    }

    /**
     * Get <p>套餐购买时刻锁定的递增步长，即相邻两个合法档位之间的积分差值。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p> 
     * @return SpecChargeStep <p>套餐购买时刻锁定的递增步长，即相邻两个合法档位之间的积分差值。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     */
    public Long getSpecChargeStep() {
        return this.SpecChargeStep;
    }

    /**
     * Set <p>套餐购买时刻锁定的递增步长，即相邻两个合法档位之间的积分差值。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     * @param SpecChargeStep <p>套餐购买时刻锁定的递增步长，即相邻两个合法档位之间的积分差值。后续运营调整客户配置不影响本套餐。仅当 SpecRuleStatus 为 locked 时返回。</p><p>单位：积分</p>
     */
    public void setSpecChargeStep(Long SpecChargeStep) {
        this.SpecChargeStep = SpecChargeStep;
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

    public DescribeTokenPlanResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeTokenPlanResponse(DescribeTokenPlanResponse source) {
        if (source.TeamId != null) {
            this.TeamId = new String(source.TeamId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StopReason != null) {
            this.StopReason = new String(source.StopReason);
        }
        if (source.ApiKeyMax != null) {
            this.ApiKeyMax = new Long(source.ApiKeyMax);
        }
        if (source.PrepayResourceID != null) {
            this.PrepayResourceID = new String(source.PrepayResourceID);
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.PackageInfo != null) {
            this.PackageInfo = new TokenPlanPackageInfo(source.PackageInfo);
        }
        if (source.AutoRenewFlag != null) {
            this.AutoRenewFlag = new Long(source.AutoRenewFlag);
        }
        if (source.DowngradeSpec != null) {
            this.DowngradeSpec = new TokenPlanDowngradeSpec(source.DowngradeSpec);
        }
        if (source.ApiKeyCount != null) {
            this.ApiKeyCount = new Long(source.ApiKeyCount);
        }
        if (source.TokenSummary != null) {
            this.TokenSummary = new TokenSummary(source.TokenSummary);
        }
        if (source.ProductType != null) {
            this.ProductType = new String(source.ProductType);
        }
        if (source.SpecRuleStatus != null) {
            this.SpecRuleStatus = new String(source.SpecRuleStatus);
        }
        if (source.SpecChargeMin != null) {
            this.SpecChargeMin = new Long(source.SpecChargeMin);
        }
        if (source.SpecChargeStep != null) {
            this.SpecChargeStep = new Long(source.SpecChargeStep);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TeamId", this.TeamId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StopReason", this.StopReason);
        this.setParamSimple(map, prefix + "ApiKeyMax", this.ApiKeyMax);
        this.setParamSimple(map, prefix + "PrepayResourceID", this.PrepayResourceID);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamObj(map, prefix + "PackageInfo.", this.PackageInfo);
        this.setParamSimple(map, prefix + "AutoRenewFlag", this.AutoRenewFlag);
        this.setParamObj(map, prefix + "DowngradeSpec.", this.DowngradeSpec);
        this.setParamSimple(map, prefix + "ApiKeyCount", this.ApiKeyCount);
        this.setParamObj(map, prefix + "TokenSummary.", this.TokenSummary);
        this.setParamSimple(map, prefix + "ProductType", this.ProductType);
        this.setParamSimple(map, prefix + "SpecRuleStatus", this.SpecRuleStatus);
        this.setParamSimple(map, prefix + "SpecChargeMin", this.SpecChargeMin);
        this.setParamSimple(map, prefix + "SpecChargeStep", this.SpecChargeStep);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

