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

public class EventSubscription extends AbstractModel {

    /**
    * <p>订阅 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubscriptionId")
    @Expose
    private String SubscriptionId;

    /**
    * <p>站点 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>订阅的项目 ID 列表；为 null 表示订阅站点下全部项目</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectIds")
    @Expose
    private String [] ProjectIds;

    /**
    * <p>订阅的事件类型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EventTypes")
    @Expose
    private String [] EventTypes;

    /**
    * <p>通知方式：webhook（Webhook 推送）、internal（站内信）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NotificationType")
    @Expose
    private String NotificationType;

    /**
    * <p>Webhook 推送地址；非 webhook 方式为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TargetUrl")
    @Expose
    private String TargetUrl;

    /**
    * <p>是否启用</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsActive")
    @Expose
    private Boolean IsActive;

    /**
    * <p>创建时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>更新时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
     * Get <p>订阅 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubscriptionId <p>订阅 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSubscriptionId() {
        return this.SubscriptionId;
    }

    /**
     * Set <p>订阅 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubscriptionId <p>订阅 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubscriptionId(String SubscriptionId) {
        this.SubscriptionId = SubscriptionId;
    }

    /**
     * Get <p>站点 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ZoneId <p>站点 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ZoneId <p>站点 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>订阅的项目 ID 列表；为 null 表示订阅站点下全部项目</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectIds <p>订阅的项目 ID 列表；为 null 表示订阅站点下全部项目</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getProjectIds() {
        return this.ProjectIds;
    }

    /**
     * Set <p>订阅的项目 ID 列表；为 null 表示订阅站点下全部项目</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectIds <p>订阅的项目 ID 列表；为 null 表示订阅站点下全部项目</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectIds(String [] ProjectIds) {
        this.ProjectIds = ProjectIds;
    }

    /**
     * Get <p>订阅的事件类型列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EventTypes <p>订阅的事件类型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getEventTypes() {
        return this.EventTypes;
    }

    /**
     * Set <p>订阅的事件类型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EventTypes <p>订阅的事件类型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEventTypes(String [] EventTypes) {
        this.EventTypes = EventTypes;
    }

    /**
     * Get <p>通知方式：webhook（Webhook 推送）、internal（站内信）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NotificationType <p>通知方式：webhook（Webhook 推送）、internal（站内信）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNotificationType() {
        return this.NotificationType;
    }

    /**
     * Set <p>通知方式：webhook（Webhook 推送）、internal（站内信）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NotificationType <p>通知方式：webhook（Webhook 推送）、internal（站内信）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNotificationType(String NotificationType) {
        this.NotificationType = NotificationType;
    }

    /**
     * Get <p>Webhook 推送地址；非 webhook 方式为 null</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TargetUrl <p>Webhook 推送地址；非 webhook 方式为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTargetUrl() {
        return this.TargetUrl;
    }

    /**
     * Set <p>Webhook 推送地址；非 webhook 方式为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TargetUrl <p>Webhook 推送地址；非 webhook 方式为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTargetUrl(String TargetUrl) {
        this.TargetUrl = TargetUrl;
    }

    /**
     * Get <p>是否启用</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsActive <p>是否启用</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>是否启用</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsActive <p>是否启用</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    /**
     * Get <p>创建时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedAt <p>创建时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>创建时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedAt <p>创建时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>更新时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdatedAt <p>更新时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>更新时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdatedAt <p>更新时间，ISO 8601 格式（UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    public EventSubscription() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EventSubscription(EventSubscription source) {
        if (source.SubscriptionId != null) {
            this.SubscriptionId = new String(source.SubscriptionId);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.ProjectIds != null) {
            this.ProjectIds = new String[source.ProjectIds.length];
            for (int i = 0; i < source.ProjectIds.length; i++) {
                this.ProjectIds[i] = new String(source.ProjectIds[i]);
            }
        }
        if (source.EventTypes != null) {
            this.EventTypes = new String[source.EventTypes.length];
            for (int i = 0; i < source.EventTypes.length; i++) {
                this.EventTypes[i] = new String(source.EventTypes[i]);
            }
        }
        if (source.NotificationType != null) {
            this.NotificationType = new String(source.NotificationType);
        }
        if (source.TargetUrl != null) {
            this.TargetUrl = new String(source.TargetUrl);
        }
        if (source.IsActive != null) {
            this.IsActive = new Boolean(source.IsActive);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubscriptionId", this.SubscriptionId);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArraySimple(map, prefix + "ProjectIds.", this.ProjectIds);
        this.setParamArraySimple(map, prefix + "EventTypes.", this.EventTypes);
        this.setParamSimple(map, prefix + "NotificationType", this.NotificationType);
        this.setParamSimple(map, prefix + "TargetUrl", this.TargetUrl);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);

    }
}

