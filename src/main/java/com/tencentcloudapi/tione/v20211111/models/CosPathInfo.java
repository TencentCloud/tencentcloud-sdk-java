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

public class CosPathInfo extends AbstractModel {

    /**
    * <p>存储桶</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Bucket")
    @Expose
    private String Bucket;

    /**
    * <p>所在地域</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>路径列表，目前只支持单个</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Paths")
    @Expose
    private String [] Paths;

    /**
    * <p>COSFS 自定义挂载参数，用于覆盖 cosfs2 默认配置。</p>
    */
    @SerializedName("MountParams")
    @Expose
    private String MountParams;

    /**
     * Get <p>存储桶</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Bucket <p>存储桶</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBucket() {
        return this.Bucket;
    }

    /**
     * Set <p>存储桶</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Bucket <p>存储桶</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBucket(String Bucket) {
        this.Bucket = Bucket;
    }

    /**
     * Get <p>所在地域</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Region <p>所在地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>所在地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Region <p>所在地域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>路径列表，目前只支持单个</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Paths <p>路径列表，目前只支持单个</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getPaths() {
        return this.Paths;
    }

    /**
     * Set <p>路径列表，目前只支持单个</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Paths <p>路径列表，目前只支持单个</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPaths(String [] Paths) {
        this.Paths = Paths;
    }

    /**
     * Get <p>COSFS 自定义挂载参数，用于覆盖 cosfs2 默认配置。</p> 
     * @return MountParams <p>COSFS 自定义挂载参数，用于覆盖 cosfs2 默认配置。</p>
     */
    public String getMountParams() {
        return this.MountParams;
    }

    /**
     * Set <p>COSFS 自定义挂载参数，用于覆盖 cosfs2 默认配置。</p>
     * @param MountParams <p>COSFS 自定义挂载参数，用于覆盖 cosfs2 默认配置。</p>
     */
    public void setMountParams(String MountParams) {
        this.MountParams = MountParams;
    }

    public CosPathInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CosPathInfo(CosPathInfo source) {
        if (source.Bucket != null) {
            this.Bucket = new String(source.Bucket);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Paths != null) {
            this.Paths = new String[source.Paths.length];
            for (int i = 0; i < source.Paths.length; i++) {
                this.Paths[i] = new String(source.Paths[i]);
            }
        }
        if (source.MountParams != null) {
            this.MountParams = new String(source.MountParams);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Bucket", this.Bucket);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamArraySimple(map, prefix + "Paths.", this.Paths);
        this.setParamSimple(map, prefix + "MountParams", this.MountParams);

    }
}

