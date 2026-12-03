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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ConversationSecureInputItem extends AbstractModel {

    /**
    * <p>安全输入项Key</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>安全输入项显示名称</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>安全输入项描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>安全输入项值</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>是否必填</p>
    */
    @SerializedName("IsRequired")
    @Expose
    private Boolean IsRequired;

    /**
     * Get <p>安全输入项Key</p> 
     * @return Key <p>安全输入项Key</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>安全输入项Key</p>
     * @param Key <p>安全输入项Key</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>安全输入项显示名称</p> 
     * @return Label <p>安全输入项显示名称</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>安全输入项显示名称</p>
     * @param Label <p>安全输入项显示名称</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>安全输入项描述</p> 
     * @return Description <p>安全输入项描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>安全输入项描述</p>
     * @param Description <p>安全输入项描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>安全输入项值</p> 
     * @return Value <p>安全输入项值</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>安全输入项值</p>
     * @param Value <p>安全输入项值</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>是否必填</p> 
     * @return IsRequired <p>是否必填</p>
     */
    public Boolean getIsRequired() {
        return this.IsRequired;
    }

    /**
     * Set <p>是否必填</p>
     * @param IsRequired <p>是否必填</p>
     */
    public void setIsRequired(Boolean IsRequired) {
        this.IsRequired = IsRequired;
    }

    public ConversationSecureInputItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConversationSecureInputItem(ConversationSecureInputItem source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.IsRequired != null) {
            this.IsRequired = new Boolean(source.IsRequired);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "IsRequired", this.IsRequired);

    }
}

