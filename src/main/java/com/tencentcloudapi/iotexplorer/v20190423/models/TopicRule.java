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
package com.tencentcloudapi.iotexplorer.v20190423.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TopicRule extends AbstractModel {

    /**
    * <p>规则名称。</p>
    */
    @SerializedName("RuleName")
    @Expose
    private String RuleName;

    /**
    * <p>规则的SQL语句，如： SELECT * FROM &#39;pid/dname/event&#39;，然后对其进行base64编码，得：U0VMRUNUICogRlJPTSAncGlkL2RuYW1lL2V2ZW50Jw==</p>
    */
    @SerializedName("Sql")
    @Expose
    private String Sql;

    /**
    * <p>规则描述。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>行为的JSON字符串。</p>
    */
    @SerializedName("Actions")
    @Expose
    private String Actions;

    /**
    * <p>是否禁用规则</p>
    */
    @SerializedName("RuleDisabled")
    @Expose
    private Boolean RuleDisabled;

    /**
    * <p>实例id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
     * Get <p>规则名称。</p> 
     * @return RuleName <p>规则名称。</p>
     */
    public String getRuleName() {
        return this.RuleName;
    }

    /**
     * Set <p>规则名称。</p>
     * @param RuleName <p>规则名称。</p>
     */
    public void setRuleName(String RuleName) {
        this.RuleName = RuleName;
    }

    /**
     * Get <p>规则的SQL语句，如： SELECT * FROM &#39;pid/dname/event&#39;，然后对其进行base64编码，得：U0VMRUNUICogRlJPTSAncGlkL2RuYW1lL2V2ZW50Jw==</p> 
     * @return Sql <p>规则的SQL语句，如： SELECT * FROM &#39;pid/dname/event&#39;，然后对其进行base64编码，得：U0VMRUNUICogRlJPTSAncGlkL2RuYW1lL2V2ZW50Jw==</p>
     */
    public String getSql() {
        return this.Sql;
    }

    /**
     * Set <p>规则的SQL语句，如： SELECT * FROM &#39;pid/dname/event&#39;，然后对其进行base64编码，得：U0VMRUNUICogRlJPTSAncGlkL2RuYW1lL2V2ZW50Jw==</p>
     * @param Sql <p>规则的SQL语句，如： SELECT * FROM &#39;pid/dname/event&#39;，然后对其进行base64编码，得：U0VMRUNUICogRlJPTSAncGlkL2RuYW1lL2V2ZW50Jw==</p>
     */
    public void setSql(String Sql) {
        this.Sql = Sql;
    }

    /**
     * Get <p>规则描述。</p> 
     * @return Description <p>规则描述。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>规则描述。</p>
     * @param Description <p>规则描述。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>行为的JSON字符串。</p> 
     * @return Actions <p>行为的JSON字符串。</p>
     */
    public String getActions() {
        return this.Actions;
    }

    /**
     * Set <p>行为的JSON字符串。</p>
     * @param Actions <p>行为的JSON字符串。</p>
     */
    public void setActions(String Actions) {
        this.Actions = Actions;
    }

    /**
     * Get <p>是否禁用规则</p> 
     * @return RuleDisabled <p>是否禁用规则</p>
     */
    public Boolean getRuleDisabled() {
        return this.RuleDisabled;
    }

    /**
     * Set <p>是否禁用规则</p>
     * @param RuleDisabled <p>是否禁用规则</p>
     */
    public void setRuleDisabled(Boolean RuleDisabled) {
        this.RuleDisabled = RuleDisabled;
    }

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

    public TopicRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TopicRule(TopicRule source) {
        if (source.RuleName != null) {
            this.RuleName = new String(source.RuleName);
        }
        if (source.Sql != null) {
            this.Sql = new String(source.Sql);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Actions != null) {
            this.Actions = new String(source.Actions);
        }
        if (source.RuleDisabled != null) {
            this.RuleDisabled = new Boolean(source.RuleDisabled);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleName", this.RuleName);
        this.setParamSimple(map, prefix + "Sql", this.Sql);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Actions", this.Actions);
        this.setParamSimple(map, prefix + "RuleDisabled", this.RuleDisabled);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);

    }
}

