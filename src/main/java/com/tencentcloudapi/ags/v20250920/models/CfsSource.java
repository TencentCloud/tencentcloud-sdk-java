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

public class CfsSource extends AbstractModel {

    /**
    * CFS 文件系统 ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * 已固化的 CFS 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
     * Get CFS 文件系统 ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FileSystemId CFS 文件系统 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set CFS 文件系统 ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param FileSystemId CFS 文件系统 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get 已固化的 CFS 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Path 已固化的 CFS 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set 已固化的 CFS 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     * @param Path 已固化的 CFS 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    public CfsSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CfsSource(CfsSource source) {
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "Path", this.Path);

    }
}

