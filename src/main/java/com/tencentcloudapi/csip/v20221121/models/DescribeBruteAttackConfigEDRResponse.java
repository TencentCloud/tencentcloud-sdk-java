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

public class DescribeBruteAttackConfigEDRResponse extends AbstractModel {

    /**
    * <p>自定义规则（判定规则）当前生效档位，1-5条；IsDefault=true时为默认规则集的展示子集（默认3条）</p>
    */
    @SerializedName("Rules")
    @Expose
    private BruteAttackConfigRuleEDR [] Rules;

    /**
    * <p>自定义规则阻断开关：0-关 1-开</p>
    */
    @SerializedName("BanByRule")
    @Expose
    private Long BanByRule;

    /**
    * <p>内置黑IP阻断开关：0-关 1-开</p>
    */
    @SerializedName("BanBlackIp")
    @Expose
    private Long BanBlackIp;

    /**
    * <p>内置漏洞IP阻断开关：0-关 1-开</p>
    */
    @SerializedName("BanVulIp")
    @Expose
    private Long BanVulIp;

    /**
    * <p>阻断时长，单位秒；IsDefault=true时为默认值3600</p>
    */
    @SerializedName("BanTtl")
    @Expose
    private Long BanTtl;

    /**
    * <p>自定义规则生效资产范围：0-指定主机（CustomQuuids或CustomTagIds命中） 1-全部主机</p>
    */
    @SerializedName("CustomScope")
    @Expose
    private Long CustomScope;

    /**
    * <p>自定义规则-自选主机QUUID列表（CustomScope=0时有效）</p>
    */
    @SerializedName("CustomQuuids")
    @Expose
    private String [] CustomQuuids;

    /**
    * <p>自定义规则-剔除主机QUUID列表，优先级最高，对所有CustomScope生效</p>
    */
    @SerializedName("CustomExcludeQuuids")
    @Expose
    private String [] CustomExcludeQuuids;

    /**
    * <p>自定义规则-安全中心标签ID列表（CustomScope=0时与CustomQuuids为或关系）</p>
    */
    @SerializedName("CustomTagIds")
    @Expose
    private String [] CustomTagIds;

    /**
    * <p>内置规则生效资产范围：0-指定主机（SystemQuuids或SystemTagIds命中） 1-全部主机</p>
    */
    @SerializedName("SystemScope")
    @Expose
    private Long SystemScope;

    /**
    * <p>内置规则-自选主机QUUID列表（SystemScope=0时有效）</p>
    */
    @SerializedName("SystemQuuids")
    @Expose
    private String [] SystemQuuids;

    /**
    * <p>内置规则-剔除主机QUUID列表，优先级最高，对所有SystemScope生效</p>
    */
    @SerializedName("SystemExcludeQuuids")
    @Expose
    private String [] SystemExcludeQuuids;

    /**
    * <p>内置规则-安全中心标签ID列表（SystemScope=0时与SystemQuuids为或关系）</p>
    */
    @SerializedName("SystemTagIds")
    @Expose
    private String [] SystemTagIds;

    /**
    * <p>true表示该租户从未保存过判定规则，Rules与BanTtl为默认值（未落库）；false表示库中已保存的配置</p>
    */
    @SerializedName("IsDefault")
    @Expose
    private Boolean IsDefault;

    /**
    * <p>最近修改时间（YYYY-MM-DD HH:MM:SS），IsDefault=true时为空串</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>是否开启智能过白</p><p>枚举值：</p><ul><li>0： 关闭</li><li>1： 开启</li></ul>
    */
    @SerializedName("OpenSmartMode")
    @Expose
    private Long OpenSmartMode;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>自定义规则（判定规则）当前生效档位，1-5条；IsDefault=true时为默认规则集的展示子集（默认3条）</p> 
     * @return Rules <p>自定义规则（判定规则）当前生效档位，1-5条；IsDefault=true时为默认规则集的展示子集（默认3条）</p>
     */
    public BruteAttackConfigRuleEDR [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>自定义规则（判定规则）当前生效档位，1-5条；IsDefault=true时为默认规则集的展示子集（默认3条）</p>
     * @param Rules <p>自定义规则（判定规则）当前生效档位，1-5条；IsDefault=true时为默认规则集的展示子集（默认3条）</p>
     */
    public void setRules(BruteAttackConfigRuleEDR [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>自定义规则阻断开关：0-关 1-开</p> 
     * @return BanByRule <p>自定义规则阻断开关：0-关 1-开</p>
     */
    public Long getBanByRule() {
        return this.BanByRule;
    }

    /**
     * Set <p>自定义规则阻断开关：0-关 1-开</p>
     * @param BanByRule <p>自定义规则阻断开关：0-关 1-开</p>
     */
    public void setBanByRule(Long BanByRule) {
        this.BanByRule = BanByRule;
    }

    /**
     * Get <p>内置黑IP阻断开关：0-关 1-开</p> 
     * @return BanBlackIp <p>内置黑IP阻断开关：0-关 1-开</p>
     */
    public Long getBanBlackIp() {
        return this.BanBlackIp;
    }

    /**
     * Set <p>内置黑IP阻断开关：0-关 1-开</p>
     * @param BanBlackIp <p>内置黑IP阻断开关：0-关 1-开</p>
     */
    public void setBanBlackIp(Long BanBlackIp) {
        this.BanBlackIp = BanBlackIp;
    }

    /**
     * Get <p>内置漏洞IP阻断开关：0-关 1-开</p> 
     * @return BanVulIp <p>内置漏洞IP阻断开关：0-关 1-开</p>
     */
    public Long getBanVulIp() {
        return this.BanVulIp;
    }

    /**
     * Set <p>内置漏洞IP阻断开关：0-关 1-开</p>
     * @param BanVulIp <p>内置漏洞IP阻断开关：0-关 1-开</p>
     */
    public void setBanVulIp(Long BanVulIp) {
        this.BanVulIp = BanVulIp;
    }

    /**
     * Get <p>阻断时长，单位秒；IsDefault=true时为默认值3600</p> 
     * @return BanTtl <p>阻断时长，单位秒；IsDefault=true时为默认值3600</p>
     */
    public Long getBanTtl() {
        return this.BanTtl;
    }

    /**
     * Set <p>阻断时长，单位秒；IsDefault=true时为默认值3600</p>
     * @param BanTtl <p>阻断时长，单位秒；IsDefault=true时为默认值3600</p>
     */
    public void setBanTtl(Long BanTtl) {
        this.BanTtl = BanTtl;
    }

    /**
     * Get <p>自定义规则生效资产范围：0-指定主机（CustomQuuids或CustomTagIds命中） 1-全部主机</p> 
     * @return CustomScope <p>自定义规则生效资产范围：0-指定主机（CustomQuuids或CustomTagIds命中） 1-全部主机</p>
     */
    public Long getCustomScope() {
        return this.CustomScope;
    }

    /**
     * Set <p>自定义规则生效资产范围：0-指定主机（CustomQuuids或CustomTagIds命中） 1-全部主机</p>
     * @param CustomScope <p>自定义规则生效资产范围：0-指定主机（CustomQuuids或CustomTagIds命中） 1-全部主机</p>
     */
    public void setCustomScope(Long CustomScope) {
        this.CustomScope = CustomScope;
    }

    /**
     * Get <p>自定义规则-自选主机QUUID列表（CustomScope=0时有效）</p> 
     * @return CustomQuuids <p>自定义规则-自选主机QUUID列表（CustomScope=0时有效）</p>
     */
    public String [] getCustomQuuids() {
        return this.CustomQuuids;
    }

    /**
     * Set <p>自定义规则-自选主机QUUID列表（CustomScope=0时有效）</p>
     * @param CustomQuuids <p>自定义规则-自选主机QUUID列表（CustomScope=0时有效）</p>
     */
    public void setCustomQuuids(String [] CustomQuuids) {
        this.CustomQuuids = CustomQuuids;
    }

    /**
     * Get <p>自定义规则-剔除主机QUUID列表，优先级最高，对所有CustomScope生效</p> 
     * @return CustomExcludeQuuids <p>自定义规则-剔除主机QUUID列表，优先级最高，对所有CustomScope生效</p>
     */
    public String [] getCustomExcludeQuuids() {
        return this.CustomExcludeQuuids;
    }

    /**
     * Set <p>自定义规则-剔除主机QUUID列表，优先级最高，对所有CustomScope生效</p>
     * @param CustomExcludeQuuids <p>自定义规则-剔除主机QUUID列表，优先级最高，对所有CustomScope生效</p>
     */
    public void setCustomExcludeQuuids(String [] CustomExcludeQuuids) {
        this.CustomExcludeQuuids = CustomExcludeQuuids;
    }

    /**
     * Get <p>自定义规则-安全中心标签ID列表（CustomScope=0时与CustomQuuids为或关系）</p> 
     * @return CustomTagIds <p>自定义规则-安全中心标签ID列表（CustomScope=0时与CustomQuuids为或关系）</p>
     */
    public String [] getCustomTagIds() {
        return this.CustomTagIds;
    }

    /**
     * Set <p>自定义规则-安全中心标签ID列表（CustomScope=0时与CustomQuuids为或关系）</p>
     * @param CustomTagIds <p>自定义规则-安全中心标签ID列表（CustomScope=0时与CustomQuuids为或关系）</p>
     */
    public void setCustomTagIds(String [] CustomTagIds) {
        this.CustomTagIds = CustomTagIds;
    }

    /**
     * Get <p>内置规则生效资产范围：0-指定主机（SystemQuuids或SystemTagIds命中） 1-全部主机</p> 
     * @return SystemScope <p>内置规则生效资产范围：0-指定主机（SystemQuuids或SystemTagIds命中） 1-全部主机</p>
     */
    public Long getSystemScope() {
        return this.SystemScope;
    }

    /**
     * Set <p>内置规则生效资产范围：0-指定主机（SystemQuuids或SystemTagIds命中） 1-全部主机</p>
     * @param SystemScope <p>内置规则生效资产范围：0-指定主机（SystemQuuids或SystemTagIds命中） 1-全部主机</p>
     */
    public void setSystemScope(Long SystemScope) {
        this.SystemScope = SystemScope;
    }

    /**
     * Get <p>内置规则-自选主机QUUID列表（SystemScope=0时有效）</p> 
     * @return SystemQuuids <p>内置规则-自选主机QUUID列表（SystemScope=0时有效）</p>
     */
    public String [] getSystemQuuids() {
        return this.SystemQuuids;
    }

    /**
     * Set <p>内置规则-自选主机QUUID列表（SystemScope=0时有效）</p>
     * @param SystemQuuids <p>内置规则-自选主机QUUID列表（SystemScope=0时有效）</p>
     */
    public void setSystemQuuids(String [] SystemQuuids) {
        this.SystemQuuids = SystemQuuids;
    }

    /**
     * Get <p>内置规则-剔除主机QUUID列表，优先级最高，对所有SystemScope生效</p> 
     * @return SystemExcludeQuuids <p>内置规则-剔除主机QUUID列表，优先级最高，对所有SystemScope生效</p>
     */
    public String [] getSystemExcludeQuuids() {
        return this.SystemExcludeQuuids;
    }

    /**
     * Set <p>内置规则-剔除主机QUUID列表，优先级最高，对所有SystemScope生效</p>
     * @param SystemExcludeQuuids <p>内置规则-剔除主机QUUID列表，优先级最高，对所有SystemScope生效</p>
     */
    public void setSystemExcludeQuuids(String [] SystemExcludeQuuids) {
        this.SystemExcludeQuuids = SystemExcludeQuuids;
    }

    /**
     * Get <p>内置规则-安全中心标签ID列表（SystemScope=0时与SystemQuuids为或关系）</p> 
     * @return SystemTagIds <p>内置规则-安全中心标签ID列表（SystemScope=0时与SystemQuuids为或关系）</p>
     */
    public String [] getSystemTagIds() {
        return this.SystemTagIds;
    }

    /**
     * Set <p>内置规则-安全中心标签ID列表（SystemScope=0时与SystemQuuids为或关系）</p>
     * @param SystemTagIds <p>内置规则-安全中心标签ID列表（SystemScope=0时与SystemQuuids为或关系）</p>
     */
    public void setSystemTagIds(String [] SystemTagIds) {
        this.SystemTagIds = SystemTagIds;
    }

    /**
     * Get <p>true表示该租户从未保存过判定规则，Rules与BanTtl为默认值（未落库）；false表示库中已保存的配置</p> 
     * @return IsDefault <p>true表示该租户从未保存过判定规则，Rules与BanTtl为默认值（未落库）；false表示库中已保存的配置</p>
     */
    public Boolean getIsDefault() {
        return this.IsDefault;
    }

    /**
     * Set <p>true表示该租户从未保存过判定规则，Rules与BanTtl为默认值（未落库）；false表示库中已保存的配置</p>
     * @param IsDefault <p>true表示该租户从未保存过判定规则，Rules与BanTtl为默认值（未落库）；false表示库中已保存的配置</p>
     */
    public void setIsDefault(Boolean IsDefault) {
        this.IsDefault = IsDefault;
    }

    /**
     * Get <p>最近修改时间（YYYY-MM-DD HH:MM:SS），IsDefault=true时为空串</p> 
     * @return ModifyTime <p>最近修改时间（YYYY-MM-DD HH:MM:SS），IsDefault=true时为空串</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>最近修改时间（YYYY-MM-DD HH:MM:SS），IsDefault=true时为空串</p>
     * @param ModifyTime <p>最近修改时间（YYYY-MM-DD HH:MM:SS），IsDefault=true时为空串</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>是否开启智能过白</p><p>枚举值：</p><ul><li>0： 关闭</li><li>1： 开启</li></ul> 
     * @return OpenSmartMode <p>是否开启智能过白</p><p>枚举值：</p><ul><li>0： 关闭</li><li>1： 开启</li></ul>
     */
    public Long getOpenSmartMode() {
        return this.OpenSmartMode;
    }

    /**
     * Set <p>是否开启智能过白</p><p>枚举值：</p><ul><li>0： 关闭</li><li>1： 开启</li></ul>
     * @param OpenSmartMode <p>是否开启智能过白</p><p>枚举值：</p><ul><li>0： 关闭</li><li>1： 开启</li></ul>
     */
    public void setOpenSmartMode(Long OpenSmartMode) {
        this.OpenSmartMode = OpenSmartMode;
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

    public DescribeBruteAttackConfigEDRResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBruteAttackConfigEDRResponse(DescribeBruteAttackConfigEDRResponse source) {
        if (source.Rules != null) {
            this.Rules = new BruteAttackConfigRuleEDR[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new BruteAttackConfigRuleEDR(source.Rules[i]);
            }
        }
        if (source.BanByRule != null) {
            this.BanByRule = new Long(source.BanByRule);
        }
        if (source.BanBlackIp != null) {
            this.BanBlackIp = new Long(source.BanBlackIp);
        }
        if (source.BanVulIp != null) {
            this.BanVulIp = new Long(source.BanVulIp);
        }
        if (source.BanTtl != null) {
            this.BanTtl = new Long(source.BanTtl);
        }
        if (source.CustomScope != null) {
            this.CustomScope = new Long(source.CustomScope);
        }
        if (source.CustomQuuids != null) {
            this.CustomQuuids = new String[source.CustomQuuids.length];
            for (int i = 0; i < source.CustomQuuids.length; i++) {
                this.CustomQuuids[i] = new String(source.CustomQuuids[i]);
            }
        }
        if (source.CustomExcludeQuuids != null) {
            this.CustomExcludeQuuids = new String[source.CustomExcludeQuuids.length];
            for (int i = 0; i < source.CustomExcludeQuuids.length; i++) {
                this.CustomExcludeQuuids[i] = new String(source.CustomExcludeQuuids[i]);
            }
        }
        if (source.CustomTagIds != null) {
            this.CustomTagIds = new String[source.CustomTagIds.length];
            for (int i = 0; i < source.CustomTagIds.length; i++) {
                this.CustomTagIds[i] = new String(source.CustomTagIds[i]);
            }
        }
        if (source.SystemScope != null) {
            this.SystemScope = new Long(source.SystemScope);
        }
        if (source.SystemQuuids != null) {
            this.SystemQuuids = new String[source.SystemQuuids.length];
            for (int i = 0; i < source.SystemQuuids.length; i++) {
                this.SystemQuuids[i] = new String(source.SystemQuuids[i]);
            }
        }
        if (source.SystemExcludeQuuids != null) {
            this.SystemExcludeQuuids = new String[source.SystemExcludeQuuids.length];
            for (int i = 0; i < source.SystemExcludeQuuids.length; i++) {
                this.SystemExcludeQuuids[i] = new String(source.SystemExcludeQuuids[i]);
            }
        }
        if (source.SystemTagIds != null) {
            this.SystemTagIds = new String[source.SystemTagIds.length];
            for (int i = 0; i < source.SystemTagIds.length; i++) {
                this.SystemTagIds[i] = new String(source.SystemTagIds[i]);
            }
        }
        if (source.IsDefault != null) {
            this.IsDefault = new Boolean(source.IsDefault);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.OpenSmartMode != null) {
            this.OpenSmartMode = new Long(source.OpenSmartMode);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "BanByRule", this.BanByRule);
        this.setParamSimple(map, prefix + "BanBlackIp", this.BanBlackIp);
        this.setParamSimple(map, prefix + "BanVulIp", this.BanVulIp);
        this.setParamSimple(map, prefix + "BanTtl", this.BanTtl);
        this.setParamSimple(map, prefix + "CustomScope", this.CustomScope);
        this.setParamArraySimple(map, prefix + "CustomQuuids.", this.CustomQuuids);
        this.setParamArraySimple(map, prefix + "CustomExcludeQuuids.", this.CustomExcludeQuuids);
        this.setParamArraySimple(map, prefix + "CustomTagIds.", this.CustomTagIds);
        this.setParamSimple(map, prefix + "SystemScope", this.SystemScope);
        this.setParamArraySimple(map, prefix + "SystemQuuids.", this.SystemQuuids);
        this.setParamArraySimple(map, prefix + "SystemExcludeQuuids.", this.SystemExcludeQuuids);
        this.setParamArraySimple(map, prefix + "SystemTagIds.", this.SystemTagIds);
        this.setParamSimple(map, prefix + "IsDefault", this.IsDefault);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "OpenSmartMode", this.OpenSmartMode);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

