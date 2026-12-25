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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CfsIns extends AbstractModel {

    /**
    * <p>文件系统ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CfsId")
    @Expose
    private String CfsId;

    /**
    * <p>mount id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MountInsId")
    @Expose
    private String MountInsId;

    /**
    * <p>本地mount路径</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LocalMountDir")
    @Expose
    private String LocalMountDir;

    /**
    * <p>远程mount地址</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RemoteMountDir")
    @Expose
    private String RemoteMountDir;

    /**
    * <p>用户id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * <p>用户组id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserGroupId")
    @Expose
    private String UserGroupId;

    /**
     * Get <p>文件系统ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CfsId <p>文件系统ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCfsId() {
        return this.CfsId;
    }

    /**
     * Set <p>文件系统ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CfsId <p>文件系统ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCfsId(String CfsId) {
        this.CfsId = CfsId;
    }

    /**
     * Get <p>mount id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MountInsId <p>mount id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMountInsId() {
        return this.MountInsId;
    }

    /**
     * Set <p>mount id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MountInsId <p>mount id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMountInsId(String MountInsId) {
        this.MountInsId = MountInsId;
    }

    /**
     * Get <p>本地mount路径</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LocalMountDir <p>本地mount路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLocalMountDir() {
        return this.LocalMountDir;
    }

    /**
     * Set <p>本地mount路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LocalMountDir <p>本地mount路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLocalMountDir(String LocalMountDir) {
        this.LocalMountDir = LocalMountDir;
    }

    /**
     * Get <p>远程mount地址</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RemoteMountDir <p>远程mount地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRemoteMountDir() {
        return this.RemoteMountDir;
    }

    /**
     * Set <p>远程mount地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RemoteMountDir <p>远程mount地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRemoteMountDir(String RemoteMountDir) {
        this.RemoteMountDir = RemoteMountDir;
    }

    /**
     * Get <p>用户id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserId <p>用户id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>用户id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserId <p>用户id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get <p>用户组id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserGroupId <p>用户组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserGroupId() {
        return this.UserGroupId;
    }

    /**
     * Set <p>用户组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserGroupId <p>用户组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserGroupId(String UserGroupId) {
        this.UserGroupId = UserGroupId;
    }

    public CfsIns() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CfsIns(CfsIns source) {
        if (source.CfsId != null) {
            this.CfsId = new String(source.CfsId);
        }
        if (source.MountInsId != null) {
            this.MountInsId = new String(source.MountInsId);
        }
        if (source.LocalMountDir != null) {
            this.LocalMountDir = new String(source.LocalMountDir);
        }
        if (source.RemoteMountDir != null) {
            this.RemoteMountDir = new String(source.RemoteMountDir);
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.UserGroupId != null) {
            this.UserGroupId = new String(source.UserGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CfsId", this.CfsId);
        this.setParamSimple(map, prefix + "MountInsId", this.MountInsId);
        this.setParamSimple(map, prefix + "LocalMountDir", this.LocalMountDir);
        this.setParamSimple(map, prefix + "RemoteMountDir", this.RemoteMountDir);
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "UserGroupId", this.UserGroupId);

    }
}

