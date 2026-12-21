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

public class DescribeRiskLoginDetectConfigEDRResponse extends AbstractModel {

    /**
    * <p>海外IP登录开关：0-关 1-开</p>
    */
    @SerializedName("OverseasIPEnable")
    @Expose
    private Long OverseasIPEnable;

    /**
    * <p>海外IP登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
    */
    @SerializedName("OverseasIPLevel")
    @Expose
    private Long OverseasIPLevel;

    /**
    * <p>IP非常用登录地开关：0-关 1-开</p>
    */
    @SerializedName("UnusualAreaEnable")
    @Expose
    private Long UnusualAreaEnable;

    /**
    * <p>IP非常用登录地告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
    */
    @SerializedName("UnusualAreaLevel")
    @Expose
    private Long UnusualAreaLevel;

    /**
    * <p>非工作时间登录开关：0-关 1-开</p>
    */
    @SerializedName("OffWorkTimeEnable")
    @Expose
    private Long OffWorkTimeEnable;

    /**
    * <p>非工作时间登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
    */
    @SerializedName("OffWorkTimeLevel")
    @Expose
    private Long OffWorkTimeLevel;

    /**
    * <p>合法工作时段起，HH:MM（00:00-23:59）</p>
    */
    @SerializedName("WorkTimeStart")
    @Expose
    private String WorkTimeStart;

    /**
    * <p>合法工作时段止，HH:MM（00:00-23:59）</p>
    */
    @SerializedName("WorkTimeEnd")
    @Expose
    private String WorkTimeEnd;

    /**
    * <p>生效星期，逗号分隔1-7（1=周一），空串表示全部</p>
    */
    @SerializedName("WorkDays")
    @Expose
    private String WorkDays;

    /**
    * <p>登录基线自动学习开关：0-关 1-开</p>
    */
    @SerializedName("AutoLearnEnable")
    @Expose
    private Long AutoLearnEnable;

    /**
    * <p>生效资产范围：0-指定主机（Quuids或TagIds命中） 1-全部主机</p>
    */
    @SerializedName("Scope")
    @Expose
    private Long Scope;

    /**
    * <p>自选主机QUUID列表（Scope=0时有效）</p>
    */
    @SerializedName("Quuids")
    @Expose
    private String [] Quuids;

    /**
    * <p>剔除主机QUUID列表，优先级最高，对所有Scope生效</p>
    */
    @SerializedName("ExcludeQuuids")
    @Expose
    private String [] ExcludeQuuids;

    /**
    * <p>安全中心标签ID列表（Scope=0时与Quuids为或关系）</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * <p>true表示该租户无配置记录，本响应为按付费等级构造的默认配置（未落库）；false表示库中已保存的配置</p>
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
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>海外IP登录开关：0-关 1-开</p> 
     * @return OverseasIPEnable <p>海外IP登录开关：0-关 1-开</p>
     */
    public Long getOverseasIPEnable() {
        return this.OverseasIPEnable;
    }

    /**
     * Set <p>海外IP登录开关：0-关 1-开</p>
     * @param OverseasIPEnable <p>海外IP登录开关：0-关 1-开</p>
     */
    public void setOverseasIPEnable(Long OverseasIPEnable) {
        this.OverseasIPEnable = OverseasIPEnable;
    }

    /**
     * Get <p>海外IP登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul> 
     * @return OverseasIPLevel <p>海外IP登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public Long getOverseasIPLevel() {
        return this.OverseasIPLevel;
    }

    /**
     * Set <p>海外IP登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     * @param OverseasIPLevel <p>海外IP登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public void setOverseasIPLevel(Long OverseasIPLevel) {
        this.OverseasIPLevel = OverseasIPLevel;
    }

    /**
     * Get <p>IP非常用登录地开关：0-关 1-开</p> 
     * @return UnusualAreaEnable <p>IP非常用登录地开关：0-关 1-开</p>
     */
    public Long getUnusualAreaEnable() {
        return this.UnusualAreaEnable;
    }

    /**
     * Set <p>IP非常用登录地开关：0-关 1-开</p>
     * @param UnusualAreaEnable <p>IP非常用登录地开关：0-关 1-开</p>
     */
    public void setUnusualAreaEnable(Long UnusualAreaEnable) {
        this.UnusualAreaEnable = UnusualAreaEnable;
    }

    /**
     * Get <p>IP非常用登录地告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul> 
     * @return UnusualAreaLevel <p>IP非常用登录地告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public Long getUnusualAreaLevel() {
        return this.UnusualAreaLevel;
    }

    /**
     * Set <p>IP非常用登录地告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     * @param UnusualAreaLevel <p>IP非常用登录地告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public void setUnusualAreaLevel(Long UnusualAreaLevel) {
        this.UnusualAreaLevel = UnusualAreaLevel;
    }

    /**
     * Get <p>非工作时间登录开关：0-关 1-开</p> 
     * @return OffWorkTimeEnable <p>非工作时间登录开关：0-关 1-开</p>
     */
    public Long getOffWorkTimeEnable() {
        return this.OffWorkTimeEnable;
    }

    /**
     * Set <p>非工作时间登录开关：0-关 1-开</p>
     * @param OffWorkTimeEnable <p>非工作时间登录开关：0-关 1-开</p>
     */
    public void setOffWorkTimeEnable(Long OffWorkTimeEnable) {
        this.OffWorkTimeEnable = OffWorkTimeEnable;
    }

    /**
     * Get <p>非工作时间登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul> 
     * @return OffWorkTimeLevel <p>非工作时间登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public Long getOffWorkTimeLevel() {
        return this.OffWorkTimeLevel;
    }

    /**
     * Set <p>非工作时间登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     * @param OffWorkTimeLevel <p>非工作时间登录告警等级：0高危，1提示，2中危，3低危</p><p>枚举值：</p><ul><li>0： 高危</li><li>1： 提示</li><li>2： 中危</li><li>3： 低危</li></ul>
     */
    public void setOffWorkTimeLevel(Long OffWorkTimeLevel) {
        this.OffWorkTimeLevel = OffWorkTimeLevel;
    }

    /**
     * Get <p>合法工作时段起，HH:MM（00:00-23:59）</p> 
     * @return WorkTimeStart <p>合法工作时段起，HH:MM（00:00-23:59）</p>
     */
    public String getWorkTimeStart() {
        return this.WorkTimeStart;
    }

    /**
     * Set <p>合法工作时段起，HH:MM（00:00-23:59）</p>
     * @param WorkTimeStart <p>合法工作时段起，HH:MM（00:00-23:59）</p>
     */
    public void setWorkTimeStart(String WorkTimeStart) {
        this.WorkTimeStart = WorkTimeStart;
    }

    /**
     * Get <p>合法工作时段止，HH:MM（00:00-23:59）</p> 
     * @return WorkTimeEnd <p>合法工作时段止，HH:MM（00:00-23:59）</p>
     */
    public String getWorkTimeEnd() {
        return this.WorkTimeEnd;
    }

    /**
     * Set <p>合法工作时段止，HH:MM（00:00-23:59）</p>
     * @param WorkTimeEnd <p>合法工作时段止，HH:MM（00:00-23:59）</p>
     */
    public void setWorkTimeEnd(String WorkTimeEnd) {
        this.WorkTimeEnd = WorkTimeEnd;
    }

    /**
     * Get <p>生效星期，逗号分隔1-7（1=周一），空串表示全部</p> 
     * @return WorkDays <p>生效星期，逗号分隔1-7（1=周一），空串表示全部</p>
     */
    public String getWorkDays() {
        return this.WorkDays;
    }

    /**
     * Set <p>生效星期，逗号分隔1-7（1=周一），空串表示全部</p>
     * @param WorkDays <p>生效星期，逗号分隔1-7（1=周一），空串表示全部</p>
     */
    public void setWorkDays(String WorkDays) {
        this.WorkDays = WorkDays;
    }

    /**
     * Get <p>登录基线自动学习开关：0-关 1-开</p> 
     * @return AutoLearnEnable <p>登录基线自动学习开关：0-关 1-开</p>
     */
    public Long getAutoLearnEnable() {
        return this.AutoLearnEnable;
    }

    /**
     * Set <p>登录基线自动学习开关：0-关 1-开</p>
     * @param AutoLearnEnable <p>登录基线自动学习开关：0-关 1-开</p>
     */
    public void setAutoLearnEnable(Long AutoLearnEnable) {
        this.AutoLearnEnable = AutoLearnEnable;
    }

    /**
     * Get <p>生效资产范围：0-指定主机（Quuids或TagIds命中） 1-全部主机</p> 
     * @return Scope <p>生效资产范围：0-指定主机（Quuids或TagIds命中） 1-全部主机</p>
     */
    public Long getScope() {
        return this.Scope;
    }

    /**
     * Set <p>生效资产范围：0-指定主机（Quuids或TagIds命中） 1-全部主机</p>
     * @param Scope <p>生效资产范围：0-指定主机（Quuids或TagIds命中） 1-全部主机</p>
     */
    public void setScope(Long Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>自选主机QUUID列表（Scope=0时有效）</p> 
     * @return Quuids <p>自选主机QUUID列表（Scope=0时有效）</p>
     */
    public String [] getQuuids() {
        return this.Quuids;
    }

    /**
     * Set <p>自选主机QUUID列表（Scope=0时有效）</p>
     * @param Quuids <p>自选主机QUUID列表（Scope=0时有效）</p>
     */
    public void setQuuids(String [] Quuids) {
        this.Quuids = Quuids;
    }

    /**
     * Get <p>剔除主机QUUID列表，优先级最高，对所有Scope生效</p> 
     * @return ExcludeQuuids <p>剔除主机QUUID列表，优先级最高，对所有Scope生效</p>
     */
    public String [] getExcludeQuuids() {
        return this.ExcludeQuuids;
    }

    /**
     * Set <p>剔除主机QUUID列表，优先级最高，对所有Scope生效</p>
     * @param ExcludeQuuids <p>剔除主机QUUID列表，优先级最高，对所有Scope生效</p>
     */
    public void setExcludeQuuids(String [] ExcludeQuuids) {
        this.ExcludeQuuids = ExcludeQuuids;
    }

    /**
     * Get <p>安全中心标签ID列表（Scope=0时与Quuids为或关系）</p> 
     * @return TagIds <p>安全中心标签ID列表（Scope=0时与Quuids为或关系）</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>安全中心标签ID列表（Scope=0时与Quuids为或关系）</p>
     * @param TagIds <p>安全中心标签ID列表（Scope=0时与Quuids为或关系）</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>true表示该租户无配置记录，本响应为按付费等级构造的默认配置（未落库）；false表示库中已保存的配置</p> 
     * @return IsDefault <p>true表示该租户无配置记录，本响应为按付费等级构造的默认配置（未落库）；false表示库中已保存的配置</p>
     */
    public Boolean getIsDefault() {
        return this.IsDefault;
    }

    /**
     * Set <p>true表示该租户无配置记录，本响应为按付费等级构造的默认配置（未落库）；false表示库中已保存的配置</p>
     * @param IsDefault <p>true表示该租户无配置记录，本响应为按付费等级构造的默认配置（未落库）；false表示库中已保存的配置</p>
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

    public DescribeRiskLoginDetectConfigEDRResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRiskLoginDetectConfigEDRResponse(DescribeRiskLoginDetectConfigEDRResponse source) {
        if (source.OverseasIPEnable != null) {
            this.OverseasIPEnable = new Long(source.OverseasIPEnable);
        }
        if (source.OverseasIPLevel != null) {
            this.OverseasIPLevel = new Long(source.OverseasIPLevel);
        }
        if (source.UnusualAreaEnable != null) {
            this.UnusualAreaEnable = new Long(source.UnusualAreaEnable);
        }
        if (source.UnusualAreaLevel != null) {
            this.UnusualAreaLevel = new Long(source.UnusualAreaLevel);
        }
        if (source.OffWorkTimeEnable != null) {
            this.OffWorkTimeEnable = new Long(source.OffWorkTimeEnable);
        }
        if (source.OffWorkTimeLevel != null) {
            this.OffWorkTimeLevel = new Long(source.OffWorkTimeLevel);
        }
        if (source.WorkTimeStart != null) {
            this.WorkTimeStart = new String(source.WorkTimeStart);
        }
        if (source.WorkTimeEnd != null) {
            this.WorkTimeEnd = new String(source.WorkTimeEnd);
        }
        if (source.WorkDays != null) {
            this.WorkDays = new String(source.WorkDays);
        }
        if (source.AutoLearnEnable != null) {
            this.AutoLearnEnable = new Long(source.AutoLearnEnable);
        }
        if (source.Scope != null) {
            this.Scope = new Long(source.Scope);
        }
        if (source.Quuids != null) {
            this.Quuids = new String[source.Quuids.length];
            for (int i = 0; i < source.Quuids.length; i++) {
                this.Quuids[i] = new String(source.Quuids[i]);
            }
        }
        if (source.ExcludeQuuids != null) {
            this.ExcludeQuuids = new String[source.ExcludeQuuids.length];
            for (int i = 0; i < source.ExcludeQuuids.length; i++) {
                this.ExcludeQuuids[i] = new String(source.ExcludeQuuids[i]);
            }
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.IsDefault != null) {
            this.IsDefault = new Boolean(source.IsDefault);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OverseasIPEnable", this.OverseasIPEnable);
        this.setParamSimple(map, prefix + "OverseasIPLevel", this.OverseasIPLevel);
        this.setParamSimple(map, prefix + "UnusualAreaEnable", this.UnusualAreaEnable);
        this.setParamSimple(map, prefix + "UnusualAreaLevel", this.UnusualAreaLevel);
        this.setParamSimple(map, prefix + "OffWorkTimeEnable", this.OffWorkTimeEnable);
        this.setParamSimple(map, prefix + "OffWorkTimeLevel", this.OffWorkTimeLevel);
        this.setParamSimple(map, prefix + "WorkTimeStart", this.WorkTimeStart);
        this.setParamSimple(map, prefix + "WorkTimeEnd", this.WorkTimeEnd);
        this.setParamSimple(map, prefix + "WorkDays", this.WorkDays);
        this.setParamSimple(map, prefix + "AutoLearnEnable", this.AutoLearnEnable);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamArraySimple(map, prefix + "Quuids.", this.Quuids);
        this.setParamArraySimple(map, prefix + "ExcludeQuuids.", this.ExcludeQuuids);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamSimple(map, prefix + "IsDefault", this.IsDefault);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

