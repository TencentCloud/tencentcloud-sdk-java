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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomPageRuleItem extends AbstractModel {

    /**
    * 域名
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * 规则属于哪个模块，可选值为：domain、bot、api_limit、applet、acl、cc
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * 规则ID，为空表示应用在整个域名
    */
    @SerializedName("RuleID")
    @Expose
    private String RuleID;

    /**
    * 场景ID，如果是bot自定义规则，则返回场景ID用于跳转查询
    */
    @SerializedName("SceneID")
    @Expose
    private String SceneID;

    /**
     * Get 域名 
     * @return Domain 域名
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set 域名
     * @param Domain 域名
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get 规则属于哪个模块，可选值为：domain、bot、api_limit、applet、acl、cc 
     * @return Type 规则属于哪个模块，可选值为：domain、bot、api_limit、applet、acl、cc
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set 规则属于哪个模块，可选值为：domain、bot、api_limit、applet、acl、cc
     * @param Type 规则属于哪个模块，可选值为：domain、bot、api_limit、applet、acl、cc
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get 规则ID，为空表示应用在整个域名 
     * @return RuleID 规则ID，为空表示应用在整个域名
     */
    public String getRuleID() {
        return this.RuleID;
    }

    /**
     * Set 规则ID，为空表示应用在整个域名
     * @param RuleID 规则ID，为空表示应用在整个域名
     */
    public void setRuleID(String RuleID) {
        this.RuleID = RuleID;
    }

    /**
     * Get 场景ID，如果是bot自定义规则，则返回场景ID用于跳转查询 
     * @return SceneID 场景ID，如果是bot自定义规则，则返回场景ID用于跳转查询
     */
    public String getSceneID() {
        return this.SceneID;
    }

    /**
     * Set 场景ID，如果是bot自定义规则，则返回场景ID用于跳转查询
     * @param SceneID 场景ID，如果是bot自定义规则，则返回场景ID用于跳转查询
     */
    public void setSceneID(String SceneID) {
        this.SceneID = SceneID;
    }

    public CustomPageRuleItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomPageRuleItem(CustomPageRuleItem source) {
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.RuleID != null) {
            this.RuleID = new String(source.RuleID);
        }
        if (source.SceneID != null) {
            this.SceneID = new String(source.SceneID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "RuleID", this.RuleID);
        this.setParamSimple(map, prefix + "SceneID", this.SceneID);

    }
}

