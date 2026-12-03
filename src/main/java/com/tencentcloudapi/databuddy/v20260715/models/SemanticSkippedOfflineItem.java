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

public class SemanticSkippedOfflineItem extends AbstractModel {

    /**
    * <p>对象类型：METRIC / MODEL / DIMENSION / ENTITY</p>
    */
    @SerializedName("ItemType")
    @Expose
    private String ItemType;

    /**
    * <p>对象ID</p>
    */
    @SerializedName("ItemId")
    @Expose
    private Long ItemId;

    /**
    * <p>对象名称（label优先，name兜底），用于前端展示</p>
    */
    @SerializedName("ItemName")
    @Expose
    private String ItemName;

    /**
    * <p>跳过原因（如「当前用户没有该指标的Manage权限，已跳过下线」），面向前端提示的可读文案</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get <p>对象类型：METRIC / MODEL / DIMENSION / ENTITY</p> 
     * @return ItemType <p>对象类型：METRIC / MODEL / DIMENSION / ENTITY</p>
     */
    public String getItemType() {
        return this.ItemType;
    }

    /**
     * Set <p>对象类型：METRIC / MODEL / DIMENSION / ENTITY</p>
     * @param ItemType <p>对象类型：METRIC / MODEL / DIMENSION / ENTITY</p>
     */
    public void setItemType(String ItemType) {
        this.ItemType = ItemType;
    }

    /**
     * Get <p>对象ID</p> 
     * @return ItemId <p>对象ID</p>
     */
    public Long getItemId() {
        return this.ItemId;
    }

    /**
     * Set <p>对象ID</p>
     * @param ItemId <p>对象ID</p>
     */
    public void setItemId(Long ItemId) {
        this.ItemId = ItemId;
    }

    /**
     * Get <p>对象名称（label优先，name兜底），用于前端展示</p> 
     * @return ItemName <p>对象名称（label优先，name兜底），用于前端展示</p>
     */
    public String getItemName() {
        return this.ItemName;
    }

    /**
     * Set <p>对象名称（label优先，name兜底），用于前端展示</p>
     * @param ItemName <p>对象名称（label优先，name兜底），用于前端展示</p>
     */
    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }

    /**
     * Get <p>跳过原因（如「当前用户没有该指标的Manage权限，已跳过下线」），面向前端提示的可读文案</p> 
     * @return Reason <p>跳过原因（如「当前用户没有该指标的Manage权限，已跳过下线」），面向前端提示的可读文案</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>跳过原因（如「当前用户没有该指标的Manage权限，已跳过下线」），面向前端提示的可读文案</p>
     * @param Reason <p>跳过原因（如「当前用户没有该指标的Manage权限，已跳过下线」），面向前端提示的可读文案</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public SemanticSkippedOfflineItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SemanticSkippedOfflineItem(SemanticSkippedOfflineItem source) {
        if (source.ItemType != null) {
            this.ItemType = new String(source.ItemType);
        }
        if (source.ItemId != null) {
            this.ItemId = new Long(source.ItemId);
        }
        if (source.ItemName != null) {
            this.ItemName = new String(source.ItemName);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemType", this.ItemType);
        this.setParamSimple(map, prefix + "ItemId", this.ItemId);
        this.setParamSimple(map, prefix + "ItemName", this.ItemName);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

