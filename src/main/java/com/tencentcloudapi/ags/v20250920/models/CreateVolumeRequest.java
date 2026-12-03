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

public class CreateVolumeRequest extends AbstractModel {

    /**
    * <p>数据卷名称</p>
    */
    @SerializedName("VolumeName")
    @Expose
    private String VolumeName;

    /**
    * <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul>
    */
    @SerializedName("AccessMode")
    @Expose
    private String AccessMode;

    /**
    * <p>存储类型，例如 Cos、Cfs、AgentBucket；StorageSpec 或 Storage 中对应类型的字段必须与该值一致；Volume 必填，模板派生 Volume 从 VolumeTemplate 继承</p><p>枚举值：</p><ul><li>Cos： 使用 Cos 作为 Volume 存储后端</li><li>Cfs： 使用 Cfs 作为存储后端</li></ul>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>Volume 的真实存储信息</p>
    */
    @SerializedName("Storage")
    @Expose
    private Storage Storage;

    /**
    * <p>标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>幂等 Token，最长 64 字符</p>
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

    /**
    * <p>访问底层存储使用的角色 ARN （暂未使用，目前使用沙箱工具的角色ARN）</p>
    */
    @SerializedName("StorageRoleArn")
    @Expose
    private String StorageRoleArn;

    /**
     * Get <p>数据卷名称</p> 
     * @return VolumeName <p>数据卷名称</p>
     */
    public String getVolumeName() {
        return this.VolumeName;
    }

    /**
     * Set <p>数据卷名称</p>
     * @param VolumeName <p>数据卷名称</p>
     */
    public void setVolumeName(String VolumeName) {
        this.VolumeName = VolumeName;
    }

    /**
     * Get <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul> 
     * @return AccessMode <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul>
     */
    public String getAccessMode() {
        return this.AccessMode;
    }

    /**
     * Set <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul>
     * @param AccessMode <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul>
     */
    public void setAccessMode(String AccessMode) {
        this.AccessMode = AccessMode;
    }

    /**
     * Get <p>存储类型，例如 Cos、Cfs、AgentBucket；StorageSpec 或 Storage 中对应类型的字段必须与该值一致；Volume 必填，模板派生 Volume 从 VolumeTemplate 继承</p><p>枚举值：</p><ul><li>Cos： 使用 Cos 作为 Volume 存储后端</li><li>Cfs： 使用 Cfs 作为存储后端</li></ul> 
     * @return StorageType <p>存储类型，例如 Cos、Cfs、AgentBucket；StorageSpec 或 Storage 中对应类型的字段必须与该值一致；Volume 必填，模板派生 Volume 从 VolumeTemplate 继承</p><p>枚举值：</p><ul><li>Cos： 使用 Cos 作为 Volume 存储后端</li><li>Cfs： 使用 Cfs 作为存储后端</li></ul>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>存储类型，例如 Cos、Cfs、AgentBucket；StorageSpec 或 Storage 中对应类型的字段必须与该值一致；Volume 必填，模板派生 Volume 从 VolumeTemplate 继承</p><p>枚举值：</p><ul><li>Cos： 使用 Cos 作为 Volume 存储后端</li><li>Cfs： 使用 Cfs 作为存储后端</li></ul>
     * @param StorageType <p>存储类型，例如 Cos、Cfs、AgentBucket；StorageSpec 或 Storage 中对应类型的字段必须与该值一致；Volume 必填，模板派生 Volume 从 VolumeTemplate 继承</p><p>枚举值：</p><ul><li>Cos： 使用 Cos 作为 Volume 存储后端</li><li>Cfs： 使用 Cfs 作为存储后端</li></ul>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>Volume 的真实存储信息</p> 
     * @return Storage <p>Volume 的真实存储信息</p>
     */
    public Storage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>Volume 的真实存储信息</p>
     * @param Storage <p>Volume 的真实存储信息</p>
     */
    public void setStorage(Storage Storage) {
        this.Storage = Storage;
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
     * Get <p>幂等 Token，最长 64 字符</p> 
     * @return ClientToken <p>幂等 Token，最长 64 字符</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>幂等 Token，最长 64 字符</p>
     * @param ClientToken <p>幂等 Token，最长 64 字符</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    /**
     * Get <p>访问底层存储使用的角色 ARN （暂未使用，目前使用沙箱工具的角色ARN）</p> 
     * @return StorageRoleArn <p>访问底层存储使用的角色 ARN （暂未使用，目前使用沙箱工具的角色ARN）</p>
     */
    public String getStorageRoleArn() {
        return this.StorageRoleArn;
    }

    /**
     * Set <p>访问底层存储使用的角色 ARN （暂未使用，目前使用沙箱工具的角色ARN）</p>
     * @param StorageRoleArn <p>访问底层存储使用的角色 ARN （暂未使用，目前使用沙箱工具的角色ARN）</p>
     */
    public void setStorageRoleArn(String StorageRoleArn) {
        this.StorageRoleArn = StorageRoleArn;
    }

    public CreateVolumeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVolumeRequest(CreateVolumeRequest source) {
        if (source.VolumeName != null) {
            this.VolumeName = new String(source.VolumeName);
        }
        if (source.AccessMode != null) {
            this.AccessMode = new String(source.AccessMode);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.Storage != null) {
            this.Storage = new Storage(source.Storage);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ClientToken != null) {
            this.ClientToken = new String(source.ClientToken);
        }
        if (source.StorageRoleArn != null) {
            this.StorageRoleArn = new String(source.StorageRoleArn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VolumeName", this.VolumeName);
        this.setParamSimple(map, prefix + "AccessMode", this.AccessMode);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamObj(map, prefix + "Storage.", this.Storage);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);
        this.setParamSimple(map, prefix + "StorageRoleArn", this.StorageRoleArn);

    }
}

