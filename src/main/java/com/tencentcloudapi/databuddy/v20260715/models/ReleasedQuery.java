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

public class ReleasedQuery extends AbstractModel {

    /**
    * 节点路径，用/分隔
    */
    @SerializedName("NodePath")
    @Expose
    private String NodePath;

    /**
    * SQL脚本配置
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("QueryConfig")
    @Expose
    private QueryConfig QueryConfig;

    /**
    * SQL脚本ID
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * SQL脚本名称
    */
    @SerializedName("QueryName")
    @Expose
    private String QueryName;

    /**
    * 发布版本ID
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
     * Get 节点路径，用/分隔 
     * @return NodePath 节点路径，用/分隔
     */
    public String getNodePath() {
        return this.NodePath;
    }

    /**
     * Set 节点路径，用/分隔
     * @param NodePath 节点路径，用/分隔
     */
    public void setNodePath(String NodePath) {
        this.NodePath = NodePath;
    }

    /**
     * Get SQL脚本配置
注意：此字段可能返回 null，表示取不到有效值。 
     * @return QueryConfig SQL脚本配置
注意：此字段可能返回 null，表示取不到有效值。
     */
    public QueryConfig getQueryConfig() {
        return this.QueryConfig;
    }

    /**
     * Set SQL脚本配置
注意：此字段可能返回 null，表示取不到有效值。
     * @param QueryConfig SQL脚本配置
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setQueryConfig(QueryConfig QueryConfig) {
        this.QueryConfig = QueryConfig;
    }

    /**
     * Get SQL脚本ID 
     * @return QueryId SQL脚本ID
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set SQL脚本ID
     * @param QueryId SQL脚本ID
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get SQL脚本名称 
     * @return QueryName SQL脚本名称
     */
    public String getQueryName() {
        return this.QueryName;
    }

    /**
     * Set SQL脚本名称
     * @param QueryName SQL脚本名称
     */
    public void setQueryName(String QueryName) {
        this.QueryName = QueryName;
    }

    /**
     * Get 发布版本ID 
     * @return VersionId 发布版本ID
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set 发布版本ID
     * @param VersionId 发布版本ID
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    public ReleasedQuery() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ReleasedQuery(ReleasedQuery source) {
        if (source.NodePath != null) {
            this.NodePath = new String(source.NodePath);
        }
        if (source.QueryConfig != null) {
            this.QueryConfig = new QueryConfig(source.QueryConfig);
        }
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.QueryName != null) {
            this.QueryName = new String(source.QueryName);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NodePath", this.NodePath);
        this.setParamObj(map, prefix + "QueryConfig.", this.QueryConfig);
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "QueryName", this.QueryName);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);

    }
}

