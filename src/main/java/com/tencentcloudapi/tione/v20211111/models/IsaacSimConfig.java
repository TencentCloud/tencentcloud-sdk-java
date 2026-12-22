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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class IsaacSimConfig extends AbstractModel {

    /**
    * <p>是否启用</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>访问方式：BROWSER（浏览器访问）/ STREAMING（串流访问）</p>
    */
    @SerializedName("AccessType")
    @Expose
    private String AccessType;

    /**
     * Get <p>是否启用</p> 
     * @return Enable <p>是否启用</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否启用</p>
     * @param Enable <p>是否启用</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>访问方式：BROWSER（浏览器访问）/ STREAMING（串流访问）</p> 
     * @return AccessType <p>访问方式：BROWSER（浏览器访问）/ STREAMING（串流访问）</p>
     */
    public String getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>访问方式：BROWSER（浏览器访问）/ STREAMING（串流访问）</p>
     * @param AccessType <p>访问方式：BROWSER（浏览器访问）/ STREAMING（串流访问）</p>
     */
    public void setAccessType(String AccessType) {
        this.AccessType = AccessType;
    }

    public IsaacSimConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IsaacSimConfig(IsaacSimConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.AccessType != null) {
            this.AccessType = new String(source.AccessType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);

    }
}

