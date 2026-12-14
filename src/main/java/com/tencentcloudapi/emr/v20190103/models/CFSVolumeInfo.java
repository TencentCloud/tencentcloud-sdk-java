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
package com.tencentcloudapi.emr.v20190103.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CFSVolumeInfo extends AbstractModel {

    /**
    * <p>cfs类型</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>cfs的id</p>
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * <p>挂载的子目录</p>
    */
    @SerializedName("SubPath")
    @Expose
    private String SubPath;

    /**
    * <p>是否禁用cfs</p>
    */
    @SerializedName("Disable")
    @Expose
    private Boolean Disable;

    /**
     * Get <p>cfs类型</p> 
     * @return Type <p>cfs类型</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>cfs类型</p>
     * @param Type <p>cfs类型</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>cfs的id</p> 
     * @return FileSystemId <p>cfs的id</p>
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set <p>cfs的id</p>
     * @param FileSystemId <p>cfs的id</p>
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get <p>挂载的子目录</p> 
     * @return SubPath <p>挂载的子目录</p>
     */
    public String getSubPath() {
        return this.SubPath;
    }

    /**
     * Set <p>挂载的子目录</p>
     * @param SubPath <p>挂载的子目录</p>
     */
    public void setSubPath(String SubPath) {
        this.SubPath = SubPath;
    }

    /**
     * Get <p>是否禁用cfs</p> 
     * @return Disable <p>是否禁用cfs</p>
     */
    public Boolean getDisable() {
        return this.Disable;
    }

    /**
     * Set <p>是否禁用cfs</p>
     * @param Disable <p>是否禁用cfs</p>
     */
    public void setDisable(Boolean Disable) {
        this.Disable = Disable;
    }

    public CFSVolumeInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CFSVolumeInfo(CFSVolumeInfo source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.SubPath != null) {
            this.SubPath = new String(source.SubPath);
        }
        if (source.Disable != null) {
            this.Disable = new Boolean(source.Disable);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "SubPath", this.SubPath);
        this.setParamSimple(map, prefix + "Disable", this.Disable);

    }
}

