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

public class CosSource extends AbstractModel {

    /**
    * COS 访问 Endpoint
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Endpoint")
    @Expose
    private String Endpoint;

    /**
    * COS Bucket 名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BucketName")
    @Expose
    private String BucketName;

    /**
    * 已固化的 COS Bucket 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BucketPath")
    @Expose
    private String BucketPath;

    /**
     * Get COS 访问 Endpoint
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Endpoint COS 访问 Endpoint
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndpoint() {
        return this.Endpoint;
    }

    /**
     * Set COS 访问 Endpoint
注意：此字段可能返回 null，表示取不到有效值。
     * @param Endpoint COS 访问 Endpoint
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndpoint(String Endpoint) {
        this.Endpoint = Endpoint;
    }

    /**
     * Get COS Bucket 名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BucketName COS Bucket 名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBucketName() {
        return this.BucketName;
    }

    /**
     * Set COS Bucket 名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param BucketName COS Bucket 名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBucketName(String BucketName) {
        this.BucketName = BucketName;
    }

    /**
     * Get 已固化的 COS Bucket 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BucketPath 已固化的 COS Bucket 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBucketPath() {
        return this.BucketPath;
    }

    /**
     * Set 已固化的 COS Bucket 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     * @param BucketPath 已固化的 COS Bucket 路径，不包含模板变量
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBucketPath(String BucketPath) {
        this.BucketPath = BucketPath;
    }

    public CosSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CosSource(CosSource source) {
        if (source.Endpoint != null) {
            this.Endpoint = new String(source.Endpoint);
        }
        if (source.BucketName != null) {
            this.BucketName = new String(source.BucketName);
        }
        if (source.BucketPath != null) {
            this.BucketPath = new String(source.BucketPath);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Endpoint", this.Endpoint);
        this.setParamSimple(map, prefix + "BucketName", this.BucketName);
        this.setParamSimple(map, prefix + "BucketPath", this.BucketPath);

    }
}

