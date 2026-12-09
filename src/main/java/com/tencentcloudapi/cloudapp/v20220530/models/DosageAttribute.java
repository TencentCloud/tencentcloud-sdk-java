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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DosageAttribute extends AbstractModel {

    /**
    * <p>属性 KEY</p>
    */
    @SerializedName("AttributeKey")
    @Expose
    private String AttributeKey;

    /**
    * <p>属性值</p>
    */
    @SerializedName("AttributeValue")
    @Expose
    private String AttributeValue;

    /**
     * Get <p>属性 KEY</p> 
     * @return AttributeKey <p>属性 KEY</p>
     */
    public String getAttributeKey() {
        return this.AttributeKey;
    }

    /**
     * Set <p>属性 KEY</p>
     * @param AttributeKey <p>属性 KEY</p>
     */
    public void setAttributeKey(String AttributeKey) {
        this.AttributeKey = AttributeKey;
    }

    /**
     * Get <p>属性值</p> 
     * @return AttributeValue <p>属性值</p>
     */
    public String getAttributeValue() {
        return this.AttributeValue;
    }

    /**
     * Set <p>属性值</p>
     * @param AttributeValue <p>属性值</p>
     */
    public void setAttributeValue(String AttributeValue) {
        this.AttributeValue = AttributeValue;
    }

    public DosageAttribute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DosageAttribute(DosageAttribute source) {
        if (source.AttributeKey != null) {
            this.AttributeKey = new String(source.AttributeKey);
        }
        if (source.AttributeValue != null) {
            this.AttributeValue = new String(source.AttributeValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AttributeKey", this.AttributeKey);
        this.setParamSimple(map, prefix + "AttributeValue", this.AttributeValue);

    }
}

