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

public class ResourceReservationConfig extends AbstractModel {

    /**
    * <p>是否开启重启保留资源</p><p>默认值：false</p><p>开启后，任务自动重启时会为新任务保留原任务占用的节点资源，保留时长由 ReserveDurationInHours 指定；新任务开始调度后自动释放。</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>重启保留资源的保留时长</p><p>取值范围：[1, 9999]</p><p>单位：小时</p><p>仅在 Enable 为 true 时生效；Enable 为 true 时该值必须大于 0。</p>
    */
    @SerializedName("ReserveDurationInHours")
    @Expose
    private Long ReserveDurationInHours;

    /**
     * Get <p>是否开启重启保留资源</p><p>默认值：false</p><p>开启后，任务自动重启时会为新任务保留原任务占用的节点资源，保留时长由 ReserveDurationInHours 指定；新任务开始调度后自动释放。</p> 
     * @return Enable <p>是否开启重启保留资源</p><p>默认值：false</p><p>开启后，任务自动重启时会为新任务保留原任务占用的节点资源，保留时长由 ReserveDurationInHours 指定；新任务开始调度后自动释放。</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否开启重启保留资源</p><p>默认值：false</p><p>开启后，任务自动重启时会为新任务保留原任务占用的节点资源，保留时长由 ReserveDurationInHours 指定；新任务开始调度后自动释放。</p>
     * @param Enable <p>是否开启重启保留资源</p><p>默认值：false</p><p>开启后，任务自动重启时会为新任务保留原任务占用的节点资源，保留时长由 ReserveDurationInHours 指定；新任务开始调度后自动释放。</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>重启保留资源的保留时长</p><p>取值范围：[1, 9999]</p><p>单位：小时</p><p>仅在 Enable 为 true 时生效；Enable 为 true 时该值必须大于 0。</p> 
     * @return ReserveDurationInHours <p>重启保留资源的保留时长</p><p>取值范围：[1, 9999]</p><p>单位：小时</p><p>仅在 Enable 为 true 时生效；Enable 为 true 时该值必须大于 0。</p>
     */
    public Long getReserveDurationInHours() {
        return this.ReserveDurationInHours;
    }

    /**
     * Set <p>重启保留资源的保留时长</p><p>取值范围：[1, 9999]</p><p>单位：小时</p><p>仅在 Enable 为 true 时生效；Enable 为 true 时该值必须大于 0。</p>
     * @param ReserveDurationInHours <p>重启保留资源的保留时长</p><p>取值范围：[1, 9999]</p><p>单位：小时</p><p>仅在 Enable 为 true 时生效；Enable 为 true 时该值必须大于 0。</p>
     */
    public void setReserveDurationInHours(Long ReserveDurationInHours) {
        this.ReserveDurationInHours = ReserveDurationInHours;
    }

    public ResourceReservationConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourceReservationConfig(ResourceReservationConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.ReserveDurationInHours != null) {
            this.ReserveDurationInHours = new Long(source.ReserveDurationInHours);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "ReserveDurationInHours", this.ReserveDurationInHours);

    }
}

