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

public class DescribeEventSubscriptionsRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>页码，从 1 开始</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>每页条数，取值 1~100</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>按项目 ID 筛选，返回订阅了该项目或订阅了全部项目的记录</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>按事件类型筛选，返回包含该事件类型的订阅。取值同 CreateEventSubscriptions 的 EventTypes</p>
    */
    @SerializedName("EventType")
    @Expose
    private String EventType;

    /**
    * <p>按通知方式筛选。取值：webhook（Webhook 推送）、internal（站内信）</p>
    */
    @SerializedName("NotificationType")
    @Expose
    private String NotificationType;

    /**
    * <p>按启用状态筛选</p>
    */
    @SerializedName("IsActive")
    @Expose
    private Boolean IsActive;

    /**
     * Get <p>Makers 站点 ID</p> 
     * @return ZoneId <p>Makers 站点 ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers 站点 ID</p>
     * @param ZoneId <p>Makers 站点 ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>页码，从 1 开始</p> 
     * @return PageNumber <p>页码，从 1 开始</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>页码，从 1 开始</p>
     * @param PageNumber <p>页码，从 1 开始</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>每页条数，取值 1~100</p> 
     * @return PageSize <p>每页条数，取值 1~100</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>每页条数，取值 1~100</p>
     * @param PageSize <p>每页条数，取值 1~100</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>按项目 ID 筛选，返回订阅了该项目或订阅了全部项目的记录</p> 
     * @return ProjectId <p>按项目 ID 筛选，返回订阅了该项目或订阅了全部项目的记录</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>按项目 ID 筛选，返回订阅了该项目或订阅了全部项目的记录</p>
     * @param ProjectId <p>按项目 ID 筛选，返回订阅了该项目或订阅了全部项目的记录</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>按事件类型筛选，返回包含该事件类型的订阅。取值同 CreateEventSubscriptions 的 EventTypes</p> 
     * @return EventType <p>按事件类型筛选，返回包含该事件类型的订阅。取值同 CreateEventSubscriptions 的 EventTypes</p>
     */
    public String getEventType() {
        return this.EventType;
    }

    /**
     * Set <p>按事件类型筛选，返回包含该事件类型的订阅。取值同 CreateEventSubscriptions 的 EventTypes</p>
     * @param EventType <p>按事件类型筛选，返回包含该事件类型的订阅。取值同 CreateEventSubscriptions 的 EventTypes</p>
     */
    public void setEventType(String EventType) {
        this.EventType = EventType;
    }

    /**
     * Get <p>按通知方式筛选。取值：webhook（Webhook 推送）、internal（站内信）</p> 
     * @return NotificationType <p>按通知方式筛选。取值：webhook（Webhook 推送）、internal（站内信）</p>
     */
    public String getNotificationType() {
        return this.NotificationType;
    }

    /**
     * Set <p>按通知方式筛选。取值：webhook（Webhook 推送）、internal（站内信）</p>
     * @param NotificationType <p>按通知方式筛选。取值：webhook（Webhook 推送）、internal（站内信）</p>
     */
    public void setNotificationType(String NotificationType) {
        this.NotificationType = NotificationType;
    }

    /**
     * Get <p>按启用状态筛选</p> 
     * @return IsActive <p>按启用状态筛选</p>
     */
    public Boolean getIsActive() {
        return this.IsActive;
    }

    /**
     * Set <p>按启用状态筛选</p>
     * @param IsActive <p>按启用状态筛选</p>
     */
    public void setIsActive(Boolean IsActive) {
        this.IsActive = IsActive;
    }

    public DescribeEventSubscriptionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEventSubscriptionsRequest(DescribeEventSubscriptionsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.EventType != null) {
            this.EventType = new String(source.EventType);
        }
        if (source.NotificationType != null) {
            this.NotificationType = new String(source.NotificationType);
        }
        if (source.IsActive != null) {
            this.IsActive = new Boolean(source.IsActive);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "EventType", this.EventType);
        this.setParamSimple(map, prefix + "NotificationType", this.NotificationType);
        this.setParamSimple(map, prefix + "IsActive", this.IsActive);

    }
}

