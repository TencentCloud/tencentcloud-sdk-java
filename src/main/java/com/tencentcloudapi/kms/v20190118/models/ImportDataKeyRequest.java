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
package com.tencentcloudapi.kms.v20190118.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImportDataKeyRequest extends AbstractModel {

    /**
    * <p>数据密钥的名称</p>
    */
    @SerializedName("DataKeyName")
    @Expose
    private String DataKeyName;

    /**
    * <p>如果导入的是明文数据密钥，则是base64 转换后的明文数据密钥，  如果导入的是密文数据密钥，则是由KMS GenerateDataKey接口生成的密文数据密钥。</p>
    */
    @SerializedName("ImportKeyMaterial")
    @Expose
    private String ImportKeyMaterial;

    /**
    * <p>1:密文导入(由KMS接口生成的密文数据密钥)，2:明文导入。</p>
    */
    @SerializedName("ImportType")
    @Expose
    private Long ImportType;

    /**
    * <p>数据密钥 的描述，最大100字节</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>当导入密文数据密钥时，无需传入根密钥,如果传入会校验此KeyId是否和密文中一致。<br>当导入明文数据密钥，KeyId 不能为空，会根据指定的根密钥加密数据密钥。</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。HsmClusterId可通过查询 HSM 集群列表接口获取或在控制台查看</p>
    */
    @SerializedName("HsmClusterId")
    @Expose
    private String HsmClusterId;

    /**
    * <p>标签列表</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
     * Get <p>数据密钥的名称</p> 
     * @return DataKeyName <p>数据密钥的名称</p>
     */
    public String getDataKeyName() {
        return this.DataKeyName;
    }

    /**
     * Set <p>数据密钥的名称</p>
     * @param DataKeyName <p>数据密钥的名称</p>
     */
    public void setDataKeyName(String DataKeyName) {
        this.DataKeyName = DataKeyName;
    }

    /**
     * Get <p>如果导入的是明文数据密钥，则是base64 转换后的明文数据密钥，  如果导入的是密文数据密钥，则是由KMS GenerateDataKey接口生成的密文数据密钥。</p> 
     * @return ImportKeyMaterial <p>如果导入的是明文数据密钥，则是base64 转换后的明文数据密钥，  如果导入的是密文数据密钥，则是由KMS GenerateDataKey接口生成的密文数据密钥。</p>
     */
    public String getImportKeyMaterial() {
        return this.ImportKeyMaterial;
    }

    /**
     * Set <p>如果导入的是明文数据密钥，则是base64 转换后的明文数据密钥，  如果导入的是密文数据密钥，则是由KMS GenerateDataKey接口生成的密文数据密钥。</p>
     * @param ImportKeyMaterial <p>如果导入的是明文数据密钥，则是base64 转换后的明文数据密钥，  如果导入的是密文数据密钥，则是由KMS GenerateDataKey接口生成的密文数据密钥。</p>
     */
    public void setImportKeyMaterial(String ImportKeyMaterial) {
        this.ImportKeyMaterial = ImportKeyMaterial;
    }

    /**
     * Get <p>1:密文导入(由KMS接口生成的密文数据密钥)，2:明文导入。</p> 
     * @return ImportType <p>1:密文导入(由KMS接口生成的密文数据密钥)，2:明文导入。</p>
     */
    public Long getImportType() {
        return this.ImportType;
    }

    /**
     * Set <p>1:密文导入(由KMS接口生成的密文数据密钥)，2:明文导入。</p>
     * @param ImportType <p>1:密文导入(由KMS接口生成的密文数据密钥)，2:明文导入。</p>
     */
    public void setImportType(Long ImportType) {
        this.ImportType = ImportType;
    }

    /**
     * Get <p>数据密钥 的描述，最大100字节</p> 
     * @return Description <p>数据密钥 的描述，最大100字节</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>数据密钥 的描述，最大100字节</p>
     * @param Description <p>数据密钥 的描述，最大100字节</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>当导入密文数据密钥时，无需传入根密钥,如果传入会校验此KeyId是否和密文中一致。<br>当导入明文数据密钥，KeyId 不能为空，会根据指定的根密钥加密数据密钥。</p> 
     * @return KeyId <p>当导入密文数据密钥时，无需传入根密钥,如果传入会校验此KeyId是否和密文中一致。<br>当导入明文数据密钥，KeyId 不能为空，会根据指定的根密钥加密数据密钥。</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>当导入密文数据密钥时，无需传入根密钥,如果传入会校验此KeyId是否和密文中一致。<br>当导入明文数据密钥，KeyId 不能为空，会根据指定的根密钥加密数据密钥。</p>
     * @param KeyId <p>当导入密文数据密钥时，无需传入根密钥,如果传入会校验此KeyId是否和密文中一致。<br>当导入明文数据密钥，KeyId 不能为空，会根据指定的根密钥加密数据密钥。</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。HsmClusterId可通过查询 HSM 集群列表接口获取或在控制台查看</p> 
     * @return HsmClusterId <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。HsmClusterId可通过查询 HSM 集群列表接口获取或在控制台查看</p>
     */
    public String getHsmClusterId() {
        return this.HsmClusterId;
    }

    /**
     * Set <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。HsmClusterId可通过查询 HSM 集群列表接口获取或在控制台查看</p>
     * @param HsmClusterId <p>KMS 独享版对应的 HSM 集群 ID。如果指定HsmClusterId，表明根密钥在此集群里，会校验KeyId是否和HsmClusterId对应。HsmClusterId可通过查询 HSM 集群列表接口获取或在控制台查看</p>
     */
    public void setHsmClusterId(String HsmClusterId) {
        this.HsmClusterId = HsmClusterId;
    }

    /**
     * Get <p>标签列表</p> 
     * @return Tags <p>标签列表</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签列表</p>
     * @param Tags <p>标签列表</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    public ImportDataKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImportDataKeyRequest(ImportDataKeyRequest source) {
        if (source.DataKeyName != null) {
            this.DataKeyName = new String(source.DataKeyName);
        }
        if (source.ImportKeyMaterial != null) {
            this.ImportKeyMaterial = new String(source.ImportKeyMaterial);
        }
        if (source.ImportType != null) {
            this.ImportType = new Long(source.ImportType);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.HsmClusterId != null) {
            this.HsmClusterId = new String(source.HsmClusterId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataKeyName", this.DataKeyName);
        this.setParamSimple(map, prefix + "ImportKeyMaterial", this.ImportKeyMaterial);
        this.setParamSimple(map, prefix + "ImportType", this.ImportType);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "HsmClusterId", this.HsmClusterId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

