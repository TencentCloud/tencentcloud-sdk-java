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

public class ListEntityTypeMetasRsp extends AbstractModel {

    /**
    * 实体类型元数据列表
    */
    @SerializedName("Items")
    @Expose
    private EntityTypeMeta [] Items;

    /**
     * Get 实体类型元数据列表 
     * @return Items 实体类型元数据列表
     */
    public EntityTypeMeta [] getItems() {
        return this.Items;
    }

    /**
     * Set 实体类型元数据列表
     * @param Items 实体类型元数据列表
     */
    public void setItems(EntityTypeMeta [] Items) {
        this.Items = Items;
    }

    public ListEntityTypeMetasRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListEntityTypeMetasRsp(ListEntityTypeMetasRsp source) {
        if (source.Items != null) {
            this.Items = new EntityTypeMeta[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new EntityTypeMeta(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

