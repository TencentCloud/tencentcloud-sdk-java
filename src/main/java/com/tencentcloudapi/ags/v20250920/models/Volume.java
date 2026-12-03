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

public class Volume extends AbstractModel {

    /**
    * <p>数据卷唯一标识。</p><p>参数格式：以 vol- 开头，后接 UUID 字符串。</p><p>请使用接口返回的完整 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeId")
    @Expose
    private String VolumeId;

    /**
    * <p>Volume 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeName")
    @Expose
    private String VolumeName;

    /**
    * <p>数据卷访问模式。</p><p>枚举值：</p><ul><li>ReadWriteOnce： 同一个数据卷同一时间仅允许一个沙箱实例读写挂载。</li><li>ReadWriteMany： 允许多个沙箱实例同时读写挂载同一个数据卷。</li><li>ReadOnlyMany： 允许多个沙箱实例同时只读挂载同一个数据卷。</li></ul><p>访问模式约束同一个数据卷的并发挂载能力。AgentCBS 数据卷使用 ReadWriteOnce。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccessMode")
    @Expose
    private String AccessMode;

    /**
    * <p>数据卷回收策略。</p><p>枚举值：</p><ul><li>Retain： 沙箱实例停止后保留数据卷。</li><li>Delete： 沙箱实例停止后自动删除模板派生的 ReadWriteOnce 数据卷记录；不会删除 COS/CFS 底层数据。</li></ul><p>独立创建的数据卷使用 Retain；模板派生数据卷继承模板策略。ReadWriteMany 和 ReadOnlyMany 数据卷不会因单个实例停止而自动回收。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReclaimPolicy")
    @Expose
    private String ReclaimPolicy;

    /**
    * <p>数据卷生命周期状态。</p><p>枚举值：</p><ul><li>CREATING： 创建中。</li><li>ACTIVE： 可供引用和挂载。</li><li>DELETING： 删除中。</li><li>DELETED： 已删除。</li><li>FAILED： 创建失败。</li></ul><p>该字段不区分已挂载和未挂载；ReadWriteOnce 数据卷的当前挂载实例见 MountedInstanceId。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>数据卷存储类型。</p><p>枚举值：</p><ul><li>Cos： COS 对象存储。</li><li>Cfs： CFS 文件存储，包含 AgentCFS。</li><li>AgentCbs： AgentCBS 数据盘。</li></ul><p>Storage 中的对应成员与该值一致。AgentCFS 使用 Cfs 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>真实存储信息；内部类型字段与 StorageType 一致</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Storage")
    @Expose
    private Storage Storage;

    /**
    * <p>派生数据卷的来源存储模板 ID。</p><p>参数格式：volt-xxxxxxxx。</p><p>仅模板派生的数据卷返回；独立创建的数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VolumeTemplateId")
    @Expose
    private String VolumeTemplateId;

    /**
    * <p>模板派生数据卷实际使用的复用键。</p><p>与来源模板共同标识派生卷的复用身份，独立创建的数据卷不返回。未显式指定复用键时，ReadWriteOnce 使用系统生成的唯一键，ReadWriteMany 和 ReadOnlyMany 使用 <code>__shared__</code>。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReuseKey")
    @Expose
    private String ReuseKey;

    /**
    * <p>AgentCBS 数据盘容量。</p><p>参数格式：正整数后接 Gi，不包含前导零。</p><p>仅 AgentCbs 类型使用该字段；COS/CFS 数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Capacity")
    @Expose
    private String Capacity;

    /**
    * <p>Standalone 自有标签；派生 Volume 投影模板标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>数据卷创建时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>数据卷更新时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>数据卷预留的存储访问角色 ARN。</p><p>当前仅保存并返回该配置，不作为数据卷存储凭证来源；实际凭证仍使用 SandboxTool.RoleArn。未配置时不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageRoleArn")
    @Expose
    private String StorageRoleArn;

    /**
    * <p>当前挂载该 ReadWriteOnce 数据卷的沙箱实例 ID。</p><p>未挂载或访问模式不是 ReadWriteOnce 时不返回。</p>
    */
    @SerializedName("MountedInstanceId")
    @Expose
    private String MountedInstanceId;

    /**
     * Get <p>数据卷唯一标识。</p><p>参数格式：以 vol- 开头，后接 UUID 字符串。</p><p>请使用接口返回的完整 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeId <p>数据卷唯一标识。</p><p>参数格式：以 vol- 开头，后接 UUID 字符串。</p><p>请使用接口返回的完整 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVolumeId() {
        return this.VolumeId;
    }

    /**
     * Set <p>数据卷唯一标识。</p><p>参数格式：以 vol- 开头，后接 UUID 字符串。</p><p>请使用接口返回的完整 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeId <p>数据卷唯一标识。</p><p>参数格式：以 vol- 开头，后接 UUID 字符串。</p><p>请使用接口返回的完整 ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeId(String VolumeId) {
        this.VolumeId = VolumeId;
    }

    /**
     * Get <p>Volume 名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeName <p>Volume 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVolumeName() {
        return this.VolumeName;
    }

    /**
     * Set <p>Volume 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeName <p>Volume 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeName(String VolumeName) {
        this.VolumeName = VolumeName;
    }

    /**
     * Get <p>数据卷访问模式。</p><p>枚举值：</p><ul><li>ReadWriteOnce： 同一个数据卷同一时间仅允许一个沙箱实例读写挂载。</li><li>ReadWriteMany： 允许多个沙箱实例同时读写挂载同一个数据卷。</li><li>ReadOnlyMany： 允许多个沙箱实例同时只读挂载同一个数据卷。</li></ul><p>访问模式约束同一个数据卷的并发挂载能力。AgentCBS 数据卷使用 ReadWriteOnce。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccessMode <p>数据卷访问模式。</p><p>枚举值：</p><ul><li>ReadWriteOnce： 同一个数据卷同一时间仅允许一个沙箱实例读写挂载。</li><li>ReadWriteMany： 允许多个沙箱实例同时读写挂载同一个数据卷。</li><li>ReadOnlyMany： 允许多个沙箱实例同时只读挂载同一个数据卷。</li></ul><p>访问模式约束同一个数据卷的并发挂载能力。AgentCBS 数据卷使用 ReadWriteOnce。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAccessMode() {
        return this.AccessMode;
    }

    /**
     * Set <p>数据卷访问模式。</p><p>枚举值：</p><ul><li>ReadWriteOnce： 同一个数据卷同一时间仅允许一个沙箱实例读写挂载。</li><li>ReadWriteMany： 允许多个沙箱实例同时读写挂载同一个数据卷。</li><li>ReadOnlyMany： 允许多个沙箱实例同时只读挂载同一个数据卷。</li></ul><p>访问模式约束同一个数据卷的并发挂载能力。AgentCBS 数据卷使用 ReadWriteOnce。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccessMode <p>数据卷访问模式。</p><p>枚举值：</p><ul><li>ReadWriteOnce： 同一个数据卷同一时间仅允许一个沙箱实例读写挂载。</li><li>ReadWriteMany： 允许多个沙箱实例同时读写挂载同一个数据卷。</li><li>ReadOnlyMany： 允许多个沙箱实例同时只读挂载同一个数据卷。</li></ul><p>访问模式约束同一个数据卷的并发挂载能力。AgentCBS 数据卷使用 ReadWriteOnce。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccessMode(String AccessMode) {
        this.AccessMode = AccessMode;
    }

    /**
     * Get <p>数据卷回收策略。</p><p>枚举值：</p><ul><li>Retain： 沙箱实例停止后保留数据卷。</li><li>Delete： 沙箱实例停止后自动删除模板派生的 ReadWriteOnce 数据卷记录；不会删除 COS/CFS 底层数据。</li></ul><p>独立创建的数据卷使用 Retain；模板派生数据卷继承模板策略。ReadWriteMany 和 ReadOnlyMany 数据卷不会因单个实例停止而自动回收。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReclaimPolicy <p>数据卷回收策略。</p><p>枚举值：</p><ul><li>Retain： 沙箱实例停止后保留数据卷。</li><li>Delete： 沙箱实例停止后自动删除模板派生的 ReadWriteOnce 数据卷记录；不会删除 COS/CFS 底层数据。</li></ul><p>独立创建的数据卷使用 Retain；模板派生数据卷继承模板策略。ReadWriteMany 和 ReadOnlyMany 数据卷不会因单个实例停止而自动回收。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReclaimPolicy() {
        return this.ReclaimPolicy;
    }

    /**
     * Set <p>数据卷回收策略。</p><p>枚举值：</p><ul><li>Retain： 沙箱实例停止后保留数据卷。</li><li>Delete： 沙箱实例停止后自动删除模板派生的 ReadWriteOnce 数据卷记录；不会删除 COS/CFS 底层数据。</li></ul><p>独立创建的数据卷使用 Retain；模板派生数据卷继承模板策略。ReadWriteMany 和 ReadOnlyMany 数据卷不会因单个实例停止而自动回收。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReclaimPolicy <p>数据卷回收策略。</p><p>枚举值：</p><ul><li>Retain： 沙箱实例停止后保留数据卷。</li><li>Delete： 沙箱实例停止后自动删除模板派生的 ReadWriteOnce 数据卷记录；不会删除 COS/CFS 底层数据。</li></ul><p>独立创建的数据卷使用 Retain；模板派生数据卷继承模板策略。ReadWriteMany 和 ReadOnlyMany 数据卷不会因单个实例停止而自动回收。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReclaimPolicy(String ReclaimPolicy) {
        this.ReclaimPolicy = ReclaimPolicy;
    }

    /**
     * Get <p>数据卷生命周期状态。</p><p>枚举值：</p><ul><li>CREATING： 创建中。</li><li>ACTIVE： 可供引用和挂载。</li><li>DELETING： 删除中。</li><li>DELETED： 已删除。</li><li>FAILED： 创建失败。</li></ul><p>该字段不区分已挂载和未挂载；ReadWriteOnce 数据卷的当前挂载实例见 MountedInstanceId。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>数据卷生命周期状态。</p><p>枚举值：</p><ul><li>CREATING： 创建中。</li><li>ACTIVE： 可供引用和挂载。</li><li>DELETING： 删除中。</li><li>DELETED： 已删除。</li><li>FAILED： 创建失败。</li></ul><p>该字段不区分已挂载和未挂载；ReadWriteOnce 数据卷的当前挂载实例见 MountedInstanceId。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>数据卷生命周期状态。</p><p>枚举值：</p><ul><li>CREATING： 创建中。</li><li>ACTIVE： 可供引用和挂载。</li><li>DELETING： 删除中。</li><li>DELETED： 已删除。</li><li>FAILED： 创建失败。</li></ul><p>该字段不区分已挂载和未挂载；ReadWriteOnce 数据卷的当前挂载实例见 MountedInstanceId。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>数据卷生命周期状态。</p><p>枚举值：</p><ul><li>CREATING： 创建中。</li><li>ACTIVE： 可供引用和挂载。</li><li>DELETING： 删除中。</li><li>DELETED： 已删除。</li><li>FAILED： 创建失败。</li></ul><p>该字段不区分已挂载和未挂载；ReadWriteOnce 数据卷的当前挂载实例见 MountedInstanceId。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>数据卷存储类型。</p><p>枚举值：</p><ul><li>Cos： COS 对象存储。</li><li>Cfs： CFS 文件存储，包含 AgentCFS。</li><li>AgentCbs： AgentCBS 数据盘。</li></ul><p>Storage 中的对应成员与该值一致。AgentCFS 使用 Cfs 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageType <p>数据卷存储类型。</p><p>枚举值：</p><ul><li>Cos： COS 对象存储。</li><li>Cfs： CFS 文件存储，包含 AgentCFS。</li><li>AgentCbs： AgentCBS 数据盘。</li></ul><p>Storage 中的对应成员与该值一致。AgentCFS 使用 Cfs 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>数据卷存储类型。</p><p>枚举值：</p><ul><li>Cos： COS 对象存储。</li><li>Cfs： CFS 文件存储，包含 AgentCFS。</li><li>AgentCbs： AgentCBS 数据盘。</li></ul><p>Storage 中的对应成员与该值一致。AgentCFS 使用 Cfs 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageType <p>数据卷存储类型。</p><p>枚举值：</p><ul><li>Cos： COS 对象存储。</li><li>Cfs： CFS 文件存储，包含 AgentCFS。</li><li>AgentCbs： AgentCBS 数据盘。</li></ul><p>Storage 中的对应成员与该值一致。AgentCFS 使用 Cfs 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>真实存储信息；内部类型字段与 StorageType 一致</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Storage <p>真实存储信息；内部类型字段与 StorageType 一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Storage getStorage() {
        return this.Storage;
    }

    /**
     * Set <p>真实存储信息；内部类型字段与 StorageType 一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Storage <p>真实存储信息；内部类型字段与 StorageType 一致</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorage(Storage Storage) {
        this.Storage = Storage;
    }

    /**
     * Get <p>派生数据卷的来源存储模板 ID。</p><p>参数格式：volt-xxxxxxxx。</p><p>仅模板派生的数据卷返回；独立创建的数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VolumeTemplateId <p>派生数据卷的来源存储模板 ID。</p><p>参数格式：volt-xxxxxxxx。</p><p>仅模板派生的数据卷返回；独立创建的数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVolumeTemplateId() {
        return this.VolumeTemplateId;
    }

    /**
     * Set <p>派生数据卷的来源存储模板 ID。</p><p>参数格式：volt-xxxxxxxx。</p><p>仅模板派生的数据卷返回；独立创建的数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VolumeTemplateId <p>派生数据卷的来源存储模板 ID。</p><p>参数格式：volt-xxxxxxxx。</p><p>仅模板派生的数据卷返回；独立创建的数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVolumeTemplateId(String VolumeTemplateId) {
        this.VolumeTemplateId = VolumeTemplateId;
    }

    /**
     * Get <p>模板派生数据卷实际使用的复用键。</p><p>与来源模板共同标识派生卷的复用身份，独立创建的数据卷不返回。未显式指定复用键时，ReadWriteOnce 使用系统生成的唯一键，ReadWriteMany 和 ReadOnlyMany 使用 <code>__shared__</code>。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReuseKey <p>模板派生数据卷实际使用的复用键。</p><p>与来源模板共同标识派生卷的复用身份，独立创建的数据卷不返回。未显式指定复用键时，ReadWriteOnce 使用系统生成的唯一键，ReadWriteMany 和 ReadOnlyMany 使用 <code>__shared__</code>。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReuseKey() {
        return this.ReuseKey;
    }

    /**
     * Set <p>模板派生数据卷实际使用的复用键。</p><p>与来源模板共同标识派生卷的复用身份，独立创建的数据卷不返回。未显式指定复用键时，ReadWriteOnce 使用系统生成的唯一键，ReadWriteMany 和 ReadOnlyMany 使用 <code>__shared__</code>。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReuseKey <p>模板派生数据卷实际使用的复用键。</p><p>与来源模板共同标识派生卷的复用身份，独立创建的数据卷不返回。未显式指定复用键时，ReadWriteOnce 使用系统生成的唯一键，ReadWriteMany 和 ReadOnlyMany 使用 <code>__shared__</code>。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReuseKey(String ReuseKey) {
        this.ReuseKey = ReuseKey;
    }

    /**
     * Get <p>AgentCBS 数据盘容量。</p><p>参数格式：正整数后接 Gi，不包含前导零。</p><p>仅 AgentCbs 类型使用该字段；COS/CFS 数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Capacity <p>AgentCBS 数据盘容量。</p><p>参数格式：正整数后接 Gi，不包含前导零。</p><p>仅 AgentCbs 类型使用该字段；COS/CFS 数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCapacity() {
        return this.Capacity;
    }

    /**
     * Set <p>AgentCBS 数据盘容量。</p><p>参数格式：正整数后接 Gi，不包含前导零。</p><p>仅 AgentCbs 类型使用该字段；COS/CFS 数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Capacity <p>AgentCBS 数据盘容量。</p><p>参数格式：正整数后接 Gi，不包含前导零。</p><p>仅 AgentCbs 类型使用该字段；COS/CFS 数据卷不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCapacity(String Capacity) {
        this.Capacity = Capacity;
    }

    /**
     * Get <p>Standalone 自有标签；派生 Volume 投影模板标签</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags <p>Standalone 自有标签；派生 Volume 投影模板标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Standalone 自有标签；派生 Volume 投影模板标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags <p>Standalone 自有标签；派生 Volume 投影模板标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>数据卷创建时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedAt <p>数据卷创建时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>数据卷创建时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedAt <p>数据卷创建时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>数据卷更新时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdatedAt <p>数据卷更新时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>数据卷更新时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdatedAt <p>数据卷更新时间。</p><p>参数格式：UTC 时间，格式为 YYYY-MM-DDTHH:mm:ssZ。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>数据卷预留的存储访问角色 ARN。</p><p>当前仅保存并返回该配置，不作为数据卷存储凭证来源；实际凭证仍使用 SandboxTool.RoleArn。未配置时不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageRoleArn <p>数据卷预留的存储访问角色 ARN。</p><p>当前仅保存并返回该配置，不作为数据卷存储凭证来源；实际凭证仍使用 SandboxTool.RoleArn。未配置时不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStorageRoleArn() {
        return this.StorageRoleArn;
    }

    /**
     * Set <p>数据卷预留的存储访问角色 ARN。</p><p>当前仅保存并返回该配置，不作为数据卷存储凭证来源；实际凭证仍使用 SandboxTool.RoleArn。未配置时不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageRoleArn <p>数据卷预留的存储访问角色 ARN。</p><p>当前仅保存并返回该配置，不作为数据卷存储凭证来源；实际凭证仍使用 SandboxTool.RoleArn。未配置时不返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageRoleArn(String StorageRoleArn) {
        this.StorageRoleArn = StorageRoleArn;
    }

    /**
     * Get <p>当前挂载该 ReadWriteOnce 数据卷的沙箱实例 ID。</p><p>未挂载或访问模式不是 ReadWriteOnce 时不返回。</p> 
     * @return MountedInstanceId <p>当前挂载该 ReadWriteOnce 数据卷的沙箱实例 ID。</p><p>未挂载或访问模式不是 ReadWriteOnce 时不返回。</p>
     */
    public String getMountedInstanceId() {
        return this.MountedInstanceId;
    }

    /**
     * Set <p>当前挂载该 ReadWriteOnce 数据卷的沙箱实例 ID。</p><p>未挂载或访问模式不是 ReadWriteOnce 时不返回。</p>
     * @param MountedInstanceId <p>当前挂载该 ReadWriteOnce 数据卷的沙箱实例 ID。</p><p>未挂载或访问模式不是 ReadWriteOnce 时不返回。</p>
     */
    public void setMountedInstanceId(String MountedInstanceId) {
        this.MountedInstanceId = MountedInstanceId;
    }

    public Volume() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Volume(Volume source) {
        if (source.VolumeId != null) {
            this.VolumeId = new String(source.VolumeId);
        }
        if (source.VolumeName != null) {
            this.VolumeName = new String(source.VolumeName);
        }
        if (source.AccessMode != null) {
            this.AccessMode = new String(source.AccessMode);
        }
        if (source.ReclaimPolicy != null) {
            this.ReclaimPolicy = new String(source.ReclaimPolicy);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.Storage != null) {
            this.Storage = new Storage(source.Storage);
        }
        if (source.VolumeTemplateId != null) {
            this.VolumeTemplateId = new String(source.VolumeTemplateId);
        }
        if (source.ReuseKey != null) {
            this.ReuseKey = new String(source.ReuseKey);
        }
        if (source.Capacity != null) {
            this.Capacity = new String(source.Capacity);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.StorageRoleArn != null) {
            this.StorageRoleArn = new String(source.StorageRoleArn);
        }
        if (source.MountedInstanceId != null) {
            this.MountedInstanceId = new String(source.MountedInstanceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VolumeId", this.VolumeId);
        this.setParamSimple(map, prefix + "VolumeName", this.VolumeName);
        this.setParamSimple(map, prefix + "AccessMode", this.AccessMode);
        this.setParamSimple(map, prefix + "ReclaimPolicy", this.ReclaimPolicy);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamObj(map, prefix + "Storage.", this.Storage);
        this.setParamSimple(map, prefix + "VolumeTemplateId", this.VolumeTemplateId);
        this.setParamSimple(map, prefix + "ReuseKey", this.ReuseKey);
        this.setParamSimple(map, prefix + "Capacity", this.Capacity);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamSimple(map, prefix + "StorageRoleArn", this.StorageRoleArn);
        this.setParamSimple(map, prefix + "MountedInstanceId", this.MountedInstanceId);

    }
}

