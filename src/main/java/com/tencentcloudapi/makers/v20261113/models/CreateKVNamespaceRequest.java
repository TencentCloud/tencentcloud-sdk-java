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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateKVNamespaceRequest extends AbstractModel {

    /**
    * <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>命名空间名称，1–50 位 ASCII 字母、数字、下划线或短横线；短横线不能位于首尾，也不能连续</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
     * Get <p>站点 ID，须显式指定，至少包含一个非空白字符</p> 
     * @return ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     * @param ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>命名空间名称，1–50 位 ASCII 字母、数字、下划线或短横线；短横线不能位于首尾，也不能连续</p> 
     * @return Name <p>命名空间名称，1–50 位 ASCII 字母、数字、下划线或短横线；短横线不能位于首尾，也不能连续</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>命名空间名称，1–50 位 ASCII 字母、数字、下划线或短横线；短横线不能位于首尾，也不能连续</p>
     * @param Name <p>命名空间名称，1–50 位 ASCII 字母、数字、下划线或短横线；短横线不能位于首尾，也不能连续</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    public CreateKVNamespaceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateKVNamespaceRequest(CreateKVNamespaceRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Name", this.Name);

    }
}

