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
package com.tencentcloudapi.cwp.v20180228.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyFileTamperRuleRequest extends AbstractModel {

    /**
    * <p>规则名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>规则内容</p>
    */
    @SerializedName("Rules")
    @Expose
    private FileTamperRule [] Rules;

    /**
    * <p>是否全局规则(默认否) 0：否 ，1：是，全局是Uuids 可为空</p>
    */
    @SerializedName("IsGlobal")
    @Expose
    private Long IsGlobal;

    /**
    * <p>启用状态 0: 启用 1: 已关闭</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>规则id  不填或者0表示新增</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>影响的主机uuid集合</p>
    */
    @SerializedName("Uuids")
    @Expose
    private String [] Uuids;

    /**
    * <p>风险等级 0：无， 1: 高危， 2:中危， 3: 低危</p>
    */
    @SerializedName("Level")
    @Expose
    private Long Level;

    /**
    * <p>加白处理类型</p><li>cur 仅对当前加白</li><li>all 所有符合条件加白</li>
    */
    @SerializedName("AddWhiteType")
    @Expose
    private String AddWhiteType;

    /**
     * Get <p>规则名称</p> 
     * @return Name <p>规则名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>规则名称</p>
     * @param Name <p>规则名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>规则内容</p> 
     * @return Rules <p>规则内容</p>
     */
    public FileTamperRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>规则内容</p>
     * @param Rules <p>规则内容</p>
     */
    public void setRules(FileTamperRule [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>是否全局规则(默认否) 0：否 ，1：是，全局是Uuids 可为空</p> 
     * @return IsGlobal <p>是否全局规则(默认否) 0：否 ，1：是，全局是Uuids 可为空</p>
     */
    public Long getIsGlobal() {
        return this.IsGlobal;
    }

    /**
     * Set <p>是否全局规则(默认否) 0：否 ，1：是，全局是Uuids 可为空</p>
     * @param IsGlobal <p>是否全局规则(默认否) 0：否 ，1：是，全局是Uuids 可为空</p>
     */
    public void setIsGlobal(Long IsGlobal) {
        this.IsGlobal = IsGlobal;
    }

    /**
     * Get <p>启用状态 0: 启用 1: 已关闭</p> 
     * @return Status <p>启用状态 0: 启用 1: 已关闭</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>启用状态 0: 启用 1: 已关闭</p>
     * @param Status <p>启用状态 0: 启用 1: 已关闭</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>规则id  不填或者0表示新增</p> 
     * @return Id <p>规则id  不填或者0表示新增</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>规则id  不填或者0表示新增</p>
     * @param Id <p>规则id  不填或者0表示新增</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>影响的主机uuid集合</p> 
     * @return Uuids <p>影响的主机uuid集合</p>
     */
    public String [] getUuids() {
        return this.Uuids;
    }

    /**
     * Set <p>影响的主机uuid集合</p>
     * @param Uuids <p>影响的主机uuid集合</p>
     */
    public void setUuids(String [] Uuids) {
        this.Uuids = Uuids;
    }

    /**
     * Get <p>风险等级 0：无， 1: 高危， 2:中危， 3: 低危</p> 
     * @return Level <p>风险等级 0：无， 1: 高危， 2:中危， 3: 低危</p>
     */
    public Long getLevel() {
        return this.Level;
    }

    /**
     * Set <p>风险等级 0：无， 1: 高危， 2:中危， 3: 低危</p>
     * @param Level <p>风险等级 0：无， 1: 高危， 2:中危， 3: 低危</p>
     */
    public void setLevel(Long Level) {
        this.Level = Level;
    }

    /**
     * Get <p>加白处理类型</p><li>cur 仅对当前加白</li><li>all 所有符合条件加白</li> 
     * @return AddWhiteType <p>加白处理类型</p><li>cur 仅对当前加白</li><li>all 所有符合条件加白</li>
     */
    public String getAddWhiteType() {
        return this.AddWhiteType;
    }

    /**
     * Set <p>加白处理类型</p><li>cur 仅对当前加白</li><li>all 所有符合条件加白</li>
     * @param AddWhiteType <p>加白处理类型</p><li>cur 仅对当前加白</li><li>all 所有符合条件加白</li>
     */
    public void setAddWhiteType(String AddWhiteType) {
        this.AddWhiteType = AddWhiteType;
    }

    public ModifyFileTamperRuleRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyFileTamperRuleRequest(ModifyFileTamperRuleRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Rules != null) {
            this.Rules = new FileTamperRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new FileTamperRule(source.Rules[i]);
            }
        }
        if (source.IsGlobal != null) {
            this.IsGlobal = new Long(source.IsGlobal);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Uuids != null) {
            this.Uuids = new String[source.Uuids.length];
            for (int i = 0; i < source.Uuids.length; i++) {
                this.Uuids[i] = new String(source.Uuids[i]);
            }
        }
        if (source.Level != null) {
            this.Level = new Long(source.Level);
        }
        if (source.AddWhiteType != null) {
            this.AddWhiteType = new String(source.AddWhiteType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "IsGlobal", this.IsGlobal);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamArraySimple(map, prefix + "Uuids.", this.Uuids);
        this.setParamSimple(map, prefix + "Level", this.Level);
        this.setParamSimple(map, prefix + "AddWhiteType", this.AddWhiteType);

    }
}

