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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelVersionInfo extends AbstractModel {

    /**
    * <p>版本号</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>模型版本uri</p>
    */
    @SerializedName("Uri")
    @Expose
    private String Uri;

    /**
    * <p>描述信息</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>扩展参数</p>
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * <p>别名</p>
    */
    @SerializedName("Aliases")
    @Expose
    private String [] Aliases;

    /**
    * <p>审计信息</p>
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
    * <p>数据目录名</p>
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * <p>Schema名</p>
    */
    @SerializedName("SchemaName")
    @Expose
    private String SchemaName;

    /**
    * <p>模型名字</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>标签列表</p>
    */
    @SerializedName("Tags")
    @Expose
    private AssetTagVote [] Tags;

    /**
    * <p>资产全局唯一ID</p>
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
     * Get <p>版本号</p> 
     * @return Version <p>版本号</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>版本号</p>
     * @param Version <p>版本号</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>模型版本uri</p> 
     * @return Uri <p>模型版本uri</p>
     */
    public String getUri() {
        return this.Uri;
    }

    /**
     * Set <p>模型版本uri</p>
     * @param Uri <p>模型版本uri</p>
     */
    public void setUri(String Uri) {
        this.Uri = Uri;
    }

    /**
     * Get <p>描述信息</p> 
     * @return Comment <p>描述信息</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>描述信息</p>
     * @param Comment <p>描述信息</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>扩展参数</p> 
     * @return Properties <p>扩展参数</p>
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>扩展参数</p>
     * @param Properties <p>扩展参数</p>
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>别名</p> 
     * @return Aliases <p>别名</p>
     */
    public String [] getAliases() {
        return this.Aliases;
    }

    /**
     * Set <p>别名</p>
     * @param Aliases <p>别名</p>
     */
    public void setAliases(String [] Aliases) {
        this.Aliases = Aliases;
    }

    /**
     * Get <p>审计信息</p> 
     * @return Audit <p>审计信息</p>
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set <p>审计信息</p>
     * @param Audit <p>审计信息</p>
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    /**
     * Get <p>数据目录名</p> 
     * @return CatalogName <p>数据目录名</p>
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set <p>数据目录名</p>
     * @param CatalogName <p>数据目录名</p>
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get <p>Schema名</p> 
     * @return SchemaName <p>Schema名</p>
     */
    public String getSchemaName() {
        return this.SchemaName;
    }

    /**
     * Set <p>Schema名</p>
     * @param SchemaName <p>Schema名</p>
     */
    public void setSchemaName(String SchemaName) {
        this.SchemaName = SchemaName;
    }

    /**
     * Get <p>模型名字</p> 
     * @return ModelName <p>模型名字</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>模型名字</p>
     * @param ModelName <p>模型名字</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>标签列表</p> 
     * @return Tags <p>标签列表</p>
     */
    public AssetTagVote [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签列表</p>
     * @param Tags <p>标签列表</p>
     */
    public void setTags(AssetTagVote [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>资产全局唯一ID</p> 
     * @return AssetGuid <p>资产全局唯一ID</p>
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set <p>资产全局唯一ID</p>
     * @param AssetGuid <p>资产全局唯一ID</p>
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    public ModelVersionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelVersionInfo(ModelVersionInfo source) {
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.Uri != null) {
            this.Uri = new String(source.Uri);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.Aliases != null) {
            this.Aliases = new String[source.Aliases.length];
            for (int i = 0; i < source.Aliases.length; i++) {
                this.Aliases[i] = new String(source.Aliases[i]);
            }
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.SchemaName != null) {
            this.SchemaName = new String(source.SchemaName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Tags != null) {
            this.Tags = new AssetTagVote[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AssetTagVote(source.Tags[i]);
            }
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "Uri", this.Uri);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamArraySimple(map, prefix + "Aliases.", this.Aliases);
        this.setParamObj(map, prefix + "Audit.", this.Audit);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamSimple(map, prefix + "SchemaName", this.SchemaName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);

    }
}

