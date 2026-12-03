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

public class CreateVolumeTemplateRequest extends AbstractModel {

    /**
    * <p>volume 模板名称</p>
    */
    @SerializedName("VolumeTemplateName")
    @Expose
    private String VolumeTemplateName;

    /**
    * <p>访问模式：ReadWriteOnce、ReadWriteMany 或 ReadOnlyMany</p><p>枚举值：</p><ul><li>ReadWriteOnce： 单实例独占读写</li><li>ReadWriteMany： 多实例共享读写</li><li>ReadOnlyMany： 多实例共享只读</li></ul>
    */
    @SerializedName("AccessMode")
    @Expose
    private String AccessMode;

    /**
    * <p>回收策略：Retain 或 Delete</p><p>枚举值：</p><ul><li>Retain： 派生出的 Volume 在被沙箱使用后会保留</li><li>Delete： 派生出的 Volume 在沙箱删除后会跟随删除</li></ul>
    */
    @SerializedName("ReclaimPolicy")
    @Expose
    private String ReclaimPolicy;

    /**
    * <p>模板存储规格；内部类型字段与 StorageType 一致</p>
    */
    @SerializedName("StorageSpec")
    @Expose
    private StorageSpec StorageSpec;

    /**
    * <p>存储类型，例如 Cos、Cfs、AgentBucket、AgentCBS；StorageSpec 或 Storage 中对应类型的字段必须与该值一致</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>派生 Volume 名称模板，可包含 ${reuse_key}</p>
    */
    @SerializedName("VolumeNamePattern")
    @Expose
    private String VolumeNamePattern;

    /**
    * <p>预留容量字段，COS/CFS 不生效</p>
    */
    @SerializedName("DefaultCapacity")
    @Expose
    private String DefaultCapacity;

    /**
    * <p>访问底层存储使用的角色 ARN</p>
    */
    @SerializedName("StorageRoleArn")
    @Expose
    private String StorageRoleArn;

    /**
    * <p>资源标签</p>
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
     * Get <p>volume 模板名称</p> 
     * @return VolumeTemplateName <p>volume 模板名称</p>
     */
    public String getVolumeTemplateName() {
        return this.VolumeTemplateName;
    }

    /**
     * Set <p>volume 模板名称</p>
     * @param VolumeTemplateName <p>volume 模板名称</p>
     */
    public void setVolumeTemplateName(String VolumeTemplateName) {
        this.VolumeTemplateName = VolumeTemplateName;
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
     * Get <p>回收策略：Retain 或 Delete</p><p>枚举值：</p><ul><li>Retain： 派生出的 Volume 在被沙箱使用后会保留</li><li>Delete： 派生出的 Volume 在沙箱删除后会跟随删除</li></ul> 
     * @return ReclaimPolicy <p>回收策略：Retain 或 Delete</p><p>枚举值：</p><ul><li>Retain： 派生出的 Volume 在被沙箱使用后会保留</li><li>Delete： 派生出的 Volume 在沙箱删除后会跟随删除</li></ul>
     */
    public String getReclaimPolicy() {
        return this.ReclaimPolicy;
    }

    /**
     * Set <p>回收策略：Retain 或 Delete</p><p>枚举值：</p><ul><li>Retain： 派生出的 Volume 在被沙箱使用后会保留</li><li>Delete： 派生出的 Volume 在沙箱删除后会跟随删除</li></ul>
     * @param ReclaimPolicy <p>回收策略：Retain 或 Delete</p><p>枚举值：</p><ul><li>Retain： 派生出的 Volume 在被沙箱使用后会保留</li><li>Delete： 派生出的 Volume 在沙箱删除后会跟随删除</li></ul>
     */
    public void setReclaimPolicy(String ReclaimPolicy) {
        this.ReclaimPolicy = ReclaimPolicy;
    }

    /**
     * Get <p>模板存储规格；内部类型字段与 StorageType 一致</p> 
     * @return StorageSpec <p>模板存储规格；内部类型字段与 StorageType 一致</p>
     */
    public StorageSpec getStorageSpec() {
        return this.StorageSpec;
    }

    /**
     * Set <p>模板存储规格；内部类型字段与 StorageType 一致</p>
     * @param StorageSpec <p>模板存储规格；内部类型字段与 StorageType 一致</p>
     */
    public void setStorageSpec(StorageSpec StorageSpec) {
        this.StorageSpec = StorageSpec;
    }

    /**
     * Get <p>存储类型，例如 Cos、Cfs、AgentBucket、AgentCBS；StorageSpec 或 Storage 中对应类型的字段必须与该值一致</p> 
     * @return StorageType <p>存储类型，例如 Cos、Cfs、AgentBucket、AgentCBS；StorageSpec 或 Storage 中对应类型的字段必须与该值一致</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>存储类型，例如 Cos、Cfs、AgentBucket、AgentCBS；StorageSpec 或 Storage 中对应类型的字段必须与该值一致</p>
     * @param StorageType <p>存储类型，例如 Cos、Cfs、AgentBucket、AgentCBS；StorageSpec 或 Storage 中对应类型的字段必须与该值一致</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>派生 Volume 名称模板，可包含 ${reuse_key}</p> 
     * @return VolumeNamePattern <p>派生 Volume 名称模板，可包含 ${reuse_key}</p>
     */
    public String getVolumeNamePattern() {
        return this.VolumeNamePattern;
    }

    /**
     * Set <p>派生 Volume 名称模板，可包含 ${reuse_key}</p>
     * @param VolumeNamePattern <p>派生 Volume 名称模板，可包含 ${reuse_key}</p>
     */
    public void setVolumeNamePattern(String VolumeNamePattern) {
        this.VolumeNamePattern = VolumeNamePattern;
    }

    /**
     * Get <p>预留容量字段，COS/CFS 不生效</p> 
     * @return DefaultCapacity <p>预留容量字段，COS/CFS 不生效</p>
     */
    public String getDefaultCapacity() {
        return this.DefaultCapacity;
    }

    /**
     * Set <p>预留容量字段，COS/CFS 不生效</p>
     * @param DefaultCapacity <p>预留容量字段，COS/CFS 不生效</p>
     */
    public void setDefaultCapacity(String DefaultCapacity) {
        this.DefaultCapacity = DefaultCapacity;
    }

    /**
     * Get <p>访问底层存储使用的角色 ARN</p> 
     * @return StorageRoleArn <p>访问底层存储使用的角色 ARN</p>
     */
    public String getStorageRoleArn() {
        return this.StorageRoleArn;
    }

    /**
     * Set <p>访问底层存储使用的角色 ARN</p>
     * @param StorageRoleArn <p>访问底层存储使用的角色 ARN</p>
     */
    public void setStorageRoleArn(String StorageRoleArn) {
        this.StorageRoleArn = StorageRoleArn;
    }

    /**
     * Get <p>资源标签</p> 
     * @return Tags <p>资源标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>资源标签</p>
     * @param Tags <p>资源标签</p>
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

    public CreateVolumeTemplateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateVolumeTemplateRequest(CreateVolumeTemplateRequest source) {
        if (source.VolumeTemplateName != null) {
            this.VolumeTemplateName = new String(source.VolumeTemplateName);
        }
        if (source.AccessMode != null) {
            this.AccessMode = new String(source.AccessMode);
        }
        if (source.ReclaimPolicy != null) {
            this.ReclaimPolicy = new String(source.ReclaimPolicy);
        }
        if (source.StorageSpec != null) {
            this.StorageSpec = new StorageSpec(source.StorageSpec);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.VolumeNamePattern != null) {
            this.VolumeNamePattern = new String(source.VolumeNamePattern);
        }
        if (source.DefaultCapacity != null) {
            this.DefaultCapacity = new String(source.DefaultCapacity);
        }
        if (source.StorageRoleArn != null) {
            this.StorageRoleArn = new String(source.StorageRoleArn);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VolumeTemplateName", this.VolumeTemplateName);
        this.setParamSimple(map, prefix + "AccessMode", this.AccessMode);
        this.setParamSimple(map, prefix + "ReclaimPolicy", this.ReclaimPolicy);
        this.setParamObj(map, prefix + "StorageSpec.", this.StorageSpec);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "VolumeNamePattern", this.VolumeNamePattern);
        this.setParamSimple(map, prefix + "DefaultCapacity", this.DefaultCapacity);
        this.setParamSimple(map, prefix + "StorageRoleArn", this.StorageRoleArn);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

