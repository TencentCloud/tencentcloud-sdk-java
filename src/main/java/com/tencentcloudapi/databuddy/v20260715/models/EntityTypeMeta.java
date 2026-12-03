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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EntityTypeMeta extends AbstractModel {

    /**
    * 实体类型，参考 ListEntityTypeMetas 返回值为准
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * 显示名称
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
     * Get 实体类型，参考 ListEntityTypeMetas 返回值为准 
     * @return EntityType 实体类型，参考 ListEntityTypeMetas 返回值为准
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set 实体类型，参考 ListEntityTypeMetas 返回值为准
     * @param EntityType 实体类型，参考 ListEntityTypeMetas 返回值为准
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get 显示名称 
     * @return DisplayName 显示名称
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set 显示名称
     * @param DisplayName 显示名称
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    public EntityTypeMeta() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EntityTypeMeta(EntityTypeMeta source) {
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);

    }
}

