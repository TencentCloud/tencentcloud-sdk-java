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

public class ClusterRoomInfo extends AbstractModel {

    /**
    * <p>集群id</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>机房id</p>
    */
    @SerializedName("RoomId")
    @Expose
    private String RoomId;

    /**
    * <p>队列id</p>
    */
    @SerializedName("QueueId")
    @Expose
    private String QueueId;

    /**
    * <p>供给说明</p>
    */
    @SerializedName("Supplier")
    @Expose
    private String Supplier;

    /**
     * Get <p>集群id</p> 
     * @return ClusterId <p>集群id</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群id</p>
     * @param ClusterId <p>集群id</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>机房id</p> 
     * @return RoomId <p>机房id</p>
     */
    public String getRoomId() {
        return this.RoomId;
    }

    /**
     * Set <p>机房id</p>
     * @param RoomId <p>机房id</p>
     */
    public void setRoomId(String RoomId) {
        this.RoomId = RoomId;
    }

    /**
     * Get <p>队列id</p> 
     * @return QueueId <p>队列id</p>
     */
    public String getQueueId() {
        return this.QueueId;
    }

    /**
     * Set <p>队列id</p>
     * @param QueueId <p>队列id</p>
     */
    public void setQueueId(String QueueId) {
        this.QueueId = QueueId;
    }

    /**
     * Get <p>供给说明</p> 
     * @return Supplier <p>供给说明</p>
     */
    public String getSupplier() {
        return this.Supplier;
    }

    /**
     * Set <p>供给说明</p>
     * @param Supplier <p>供给说明</p>
     */
    public void setSupplier(String Supplier) {
        this.Supplier = Supplier;
    }

    public ClusterRoomInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ClusterRoomInfo(ClusterRoomInfo source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.RoomId != null) {
            this.RoomId = new String(source.RoomId);
        }
        if (source.QueueId != null) {
            this.QueueId = new String(source.QueueId);
        }
        if (source.Supplier != null) {
            this.Supplier = new String(source.Supplier);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "RoomId", this.RoomId);
        this.setParamSimple(map, prefix + "QueueId", this.QueueId);
        this.setParamSimple(map, prefix + "Supplier", this.Supplier);

    }
}

