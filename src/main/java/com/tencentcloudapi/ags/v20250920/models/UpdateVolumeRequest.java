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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateVolumeRequest extends AbstractModel {

    /**
    * <p>稳定 Volume ID，格式 vol-xxxxxxxx</p>
    */
    @SerializedName("VolumeId")
    @Expose
    private String VolumeId;

    /**
    * <p>标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>volume 名称</p><p> 和 VolumeId 二选一</p>
    */
    @SerializedName("VolumeName")
    @Expose
    private String VolumeName;

    /**
     * Get <p>稳定 Volume ID，格式 vol-xxxxxxxx</p> 
     * @return VolumeId <p>稳定 Volume ID，格式 vol-xxxxxxxx</p>
     */
    public String getVolumeId() {
        return this.VolumeId;
    }

    /**
     * Set <p>稳定 Volume ID，格式 vol-xxxxxxxx</p>
     * @param VolumeId <p>稳定 Volume ID，格式 vol-xxxxxxxx</p>
     */
    public void setVolumeId(String VolumeId) {
        this.VolumeId = VolumeId;
    }

    /**
     * Get <p>标签</p> 
     * @return Tags <p>标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签</p>
     * @param Tags <p>标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>volume 名称</p><p> 和 VolumeId 二选一</p> 
     * @return VolumeName <p>volume 名称</p><p> 和 VolumeId 二选一</p>
     */
    public String getVolumeName() {
        return this.VolumeName;
    }

    /**
     * Set <p>volume 名称</p><p> 和 VolumeId 二选一</p>
     * @param VolumeName <p>volume 名称</p><p> 和 VolumeId 二选一</p>
     */
    public void setVolumeName(String VolumeName) {
        this.VolumeName = VolumeName;
    }

    public UpdateVolumeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateVolumeRequest(UpdateVolumeRequest source) {
        if (source.VolumeId != null) {
            this.VolumeId = new String(source.VolumeId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.VolumeName != null) {
            this.VolumeName = new String(source.VolumeName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VolumeId", this.VolumeId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "VolumeName", this.VolumeName);

    }
}

