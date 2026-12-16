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
package com.tencentcloudapi.iotexplorer.v20190423.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteCloudStorageVideoRequest extends AbstractModel {

    /**
    * <p>产品id</p>
    */
    @SerializedName("ProductId")
    @Expose
    private String ProductId;

    /**
    * <p>设备名</p>
    */
    @SerializedName("DeviceName")
    @Expose
    private String DeviceName;

    /**
    * <p>指定删除视频的开始时间</p><p>参数格式：秒级时间戳</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>指定删除视频的结束时间</p><p>参数格式：秒级时间戳</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>通道id</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private String ChannelId;

    /**
    * <p>视频fileId,与时间范围(StartTIme/EndTime)二选一</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
     * Get <p>产品id</p> 
     * @return ProductId <p>产品id</p>
     */
    public String getProductId() {
        return this.ProductId;
    }

    /**
     * Set <p>产品id</p>
     * @param ProductId <p>产品id</p>
     */
    public void setProductId(String ProductId) {
        this.ProductId = ProductId;
    }

    /**
     * Get <p>设备名</p> 
     * @return DeviceName <p>设备名</p>
     */
    public String getDeviceName() {
        return this.DeviceName;
    }

    /**
     * Set <p>设备名</p>
     * @param DeviceName <p>设备名</p>
     */
    public void setDeviceName(String DeviceName) {
        this.DeviceName = DeviceName;
    }

    /**
     * Get <p>指定删除视频的开始时间</p><p>参数格式：秒级时间戳</p> 
     * @return StartTime <p>指定删除视频的开始时间</p><p>参数格式：秒级时间戳</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>指定删除视频的开始时间</p><p>参数格式：秒级时间戳</p>
     * @param StartTime <p>指定删除视频的开始时间</p><p>参数格式：秒级时间戳</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>指定删除视频的结束时间</p><p>参数格式：秒级时间戳</p> 
     * @return EndTime <p>指定删除视频的结束时间</p><p>参数格式：秒级时间戳</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>指定删除视频的结束时间</p><p>参数格式：秒级时间戳</p>
     * @param EndTime <p>指定删除视频的结束时间</p><p>参数格式：秒级时间戳</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>通道id</p> 
     * @return ChannelId <p>通道id</p>
     */
    public String getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道id</p>
     * @param ChannelId <p>通道id</p>
     */
    public void setChannelId(String ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>视频fileId,与时间范围(StartTIme/EndTime)二选一</p> 
     * @return FileId <p>视频fileId,与时间范围(StartTIme/EndTime)二选一</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>视频fileId,与时间范围(StartTIme/EndTime)二选一</p>
     * @param FileId <p>视频fileId,与时间范围(StartTIme/EndTime)二选一</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    public DeleteCloudStorageVideoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteCloudStorageVideoRequest(DeleteCloudStorageVideoRequest source) {
        if (source.ProductId != null) {
            this.ProductId = new String(source.ProductId);
        }
        if (source.DeviceName != null) {
            this.DeviceName = new String(source.DeviceName);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ChannelId != null) {
            this.ChannelId = new String(source.ChannelId);
        }
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProductId", this.ProductId);
        this.setParamSimple(map, prefix + "DeviceName", this.DeviceName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "FileId", this.FileId);

    }
}

