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

public class CheckBashRuleParamsRequest extends AbstractModel {

    /**
    * <p>校验内容 Name或Rule ，两个都要校验时逗号分割</p>
    */
    @SerializedName("CheckField")
    @Expose
    private String CheckField;

    /**
    * <p>在事件列表中新增白名时需要提交事件ID</p>
    */
    @SerializedName("EventId")
    @Expose
    private Long EventId;

    /**
    * <p>填入的规则名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>用户填入的正则表达式：&quot;正则表达式&quot; 需与 &quot;提交EventId对应的命令内容&quot; 相匹配</p>
    */
    @SerializedName("Rule")
    @Expose
    private String Rule;

    /**
    * <p>编辑时传的规则id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
     * Get <p>校验内容 Name或Rule ，两个都要校验时逗号分割</p> 
     * @return CheckField <p>校验内容 Name或Rule ，两个都要校验时逗号分割</p>
     */
    public String getCheckField() {
        return this.CheckField;
    }

    /**
     * Set <p>校验内容 Name或Rule ，两个都要校验时逗号分割</p>
     * @param CheckField <p>校验内容 Name或Rule ，两个都要校验时逗号分割</p>
     */
    public void setCheckField(String CheckField) {
        this.CheckField = CheckField;
    }

    /**
     * Get <p>在事件列表中新增白名时需要提交事件ID</p> 
     * @return EventId <p>在事件列表中新增白名时需要提交事件ID</p>
     */
    public Long getEventId() {
        return this.EventId;
    }

    /**
     * Set <p>在事件列表中新增白名时需要提交事件ID</p>
     * @param EventId <p>在事件列表中新增白名时需要提交事件ID</p>
     */
    public void setEventId(Long EventId) {
        this.EventId = EventId;
    }

    /**
     * Get <p>填入的规则名称</p> 
     * @return Name <p>填入的规则名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>填入的规则名称</p>
     * @param Name <p>填入的规则名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>用户填入的正则表达式：&quot;正则表达式&quot; 需与 &quot;提交EventId对应的命令内容&quot; 相匹配</p> 
     * @return Rule <p>用户填入的正则表达式：&quot;正则表达式&quot; 需与 &quot;提交EventId对应的命令内容&quot; 相匹配</p>
     */
    public String getRule() {
        return this.Rule;
    }

    /**
     * Set <p>用户填入的正则表达式：&quot;正则表达式&quot; 需与 &quot;提交EventId对应的命令内容&quot; 相匹配</p>
     * @param Rule <p>用户填入的正则表达式：&quot;正则表达式&quot; 需与 &quot;提交EventId对应的命令内容&quot; 相匹配</p>
     */
    public void setRule(String Rule) {
        this.Rule = Rule;
    }

    /**
     * Get <p>编辑时传的规则id</p> 
     * @return Id <p>编辑时传的规则id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>编辑时传的规则id</p>
     * @param Id <p>编辑时传的规则id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    public CheckBashRuleParamsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CheckBashRuleParamsRequest(CheckBashRuleParamsRequest source) {
        if (source.CheckField != null) {
            this.CheckField = new String(source.CheckField);
        }
        if (source.EventId != null) {
            this.EventId = new Long(source.EventId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Rule != null) {
            this.Rule = new String(source.Rule);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CheckField", this.CheckField);
        this.setParamSimple(map, prefix + "EventId", this.EventId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Rule", this.Rule);
        this.setParamSimple(map, prefix + "Id", this.Id);

    }
}

