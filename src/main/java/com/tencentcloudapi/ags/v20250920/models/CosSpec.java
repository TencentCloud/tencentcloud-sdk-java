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

public class CosSpec extends AbstractModel {

    /**
    * <p>COS 访问域名。</p><p>填写 default 时，系统生成默认访问域名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Endpoint")
    @Expose
    private String Endpoint;

    /**
    * <p>COS 存储桶名称。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BucketName")
    @Expose
    private String BucketName;

    /**
    * <p>COS 存储桶内的路径模板。</p><p>参数格式：支持 ${reuse_key} 变量，派生时替换为实际复用键。</p><p>入参限制：新建存储模板时必须包含 ${reuse_key}。</p><p>历史固定路径模板仍兼容。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BucketPathPattern")
    @Expose
    private String BucketPathPattern;

    /**
     * Get <p>COS 访问域名。</p><p>填写 default 时，系统生成默认访问域名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Endpoint <p>COS 访问域名。</p><p>填写 default 时，系统生成默认访问域名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndpoint() {
        return this.Endpoint;
    }

    /**
     * Set <p>COS 访问域名。</p><p>填写 default 时，系统生成默认访问域名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Endpoint <p>COS 访问域名。</p><p>填写 default 时，系统生成默认访问域名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndpoint(String Endpoint) {
        this.Endpoint = Endpoint;
    }

    /**
     * Get <p>COS 存储桶名称。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BucketName <p>COS 存储桶名称。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBucketName() {
        return this.BucketName;
    }

    /**
     * Set <p>COS 存储桶名称。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BucketName <p>COS 存储桶名称。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBucketName(String BucketName) {
        this.BucketName = BucketName;
    }

    /**
     * Get <p>COS 存储桶内的路径模板。</p><p>参数格式：支持 ${reuse_key} 变量，派生时替换为实际复用键。</p><p>入参限制：新建存储模板时必须包含 ${reuse_key}。</p><p>历史固定路径模板仍兼容。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BucketPathPattern <p>COS 存储桶内的路径模板。</p><p>参数格式：支持 ${reuse_key} 变量，派生时替换为实际复用键。</p><p>入参限制：新建存储模板时必须包含 ${reuse_key}。</p><p>历史固定路径模板仍兼容。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBucketPathPattern() {
        return this.BucketPathPattern;
    }

    /**
     * Set <p>COS 存储桶内的路径模板。</p><p>参数格式：支持 ${reuse_key} 变量，派生时替换为实际复用键。</p><p>入参限制：新建存储模板时必须包含 ${reuse_key}。</p><p>历史固定路径模板仍兼容。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BucketPathPattern <p>COS 存储桶内的路径模板。</p><p>参数格式：支持 ${reuse_key} 变量，派生时替换为实际复用键。</p><p>入参限制：新建存储模板时必须包含 ${reuse_key}。</p><p>历史固定路径模板仍兼容。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBucketPathPattern(String BucketPathPattern) {
        this.BucketPathPattern = BucketPathPattern;
    }

    public CosSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CosSpec(CosSpec source) {
        if (source.Endpoint != null) {
            this.Endpoint = new String(source.Endpoint);
        }
        if (source.BucketName != null) {
            this.BucketName = new String(source.BucketName);
        }
        if (source.BucketPathPattern != null) {
            this.BucketPathPattern = new String(source.BucketPathPattern);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Endpoint", this.Endpoint);
        this.setParamSimple(map, prefix + "BucketName", this.BucketName);
        this.setParamSimple(map, prefix + "BucketPathPattern", this.BucketPathPattern);

    }
}

