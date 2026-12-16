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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProcessStatistics extends AbstractModel {

    /**
    * <p>按用户维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserStatistics")
    @Expose
    private StatItem [] UserStatistics;

    /**
    * <p>按主机维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HostStatistics")
    @Expose
    private StatItem [] HostStatistics;

    /**
    * <p>按数据库维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DBStatistics")
    @Expose
    private StatItem [] DBStatistics;

    /**
    * <p>按SQL模板维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlTplStatistics")
    @Expose
    private SqlTplStatItem [] SqlTplStatistics;

    /**
    * <p>按节点维度的统计列表（仅TDStore产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeStatistics")
    @Expose
    private NodeStatItem [] NodeStatistics;

    /**
     * Get <p>按用户维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserStatistics <p>按用户维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public StatItem [] getUserStatistics() {
        return this.UserStatistics;
    }

    /**
     * Set <p>按用户维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserStatistics <p>按用户维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserStatistics(StatItem [] UserStatistics) {
        this.UserStatistics = UserStatistics;
    }

    /**
     * Get <p>按主机维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HostStatistics <p>按主机维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public StatItem [] getHostStatistics() {
        return this.HostStatistics;
    }

    /**
     * Set <p>按主机维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HostStatistics <p>按主机维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHostStatistics(StatItem [] HostStatistics) {
        this.HostStatistics = HostStatistics;
    }

    /**
     * Get <p>按数据库维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DBStatistics <p>按数据库维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public StatItem [] getDBStatistics() {
        return this.DBStatistics;
    }

    /**
     * Set <p>按数据库维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DBStatistics <p>按数据库维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDBStatistics(StatItem [] DBStatistics) {
        this.DBStatistics = DBStatistics;
    }

    /**
     * Get <p>按SQL模板维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlTplStatistics <p>按SQL模板维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SqlTplStatItem [] getSqlTplStatistics() {
        return this.SqlTplStatistics;
    }

    /**
     * Set <p>按SQL模板维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlTplStatistics <p>按SQL模板维度的统计列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlTplStatistics(SqlTplStatItem [] SqlTplStatistics) {
        this.SqlTplStatistics = SqlTplStatistics;
    }

    /**
     * Get <p>按节点维度的统计列表（仅TDStore产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeStatistics <p>按节点维度的统计列表（仅TDStore产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NodeStatItem [] getNodeStatistics() {
        return this.NodeStatistics;
    }

    /**
     * Set <p>按节点维度的统计列表（仅TDStore产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeStatistics <p>按节点维度的统计列表（仅TDStore产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeStatistics(NodeStatItem [] NodeStatistics) {
        this.NodeStatistics = NodeStatistics;
    }

    public ProcessStatistics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProcessStatistics(ProcessStatistics source) {
        if (source.UserStatistics != null) {
            this.UserStatistics = new StatItem[source.UserStatistics.length];
            for (int i = 0; i < source.UserStatistics.length; i++) {
                this.UserStatistics[i] = new StatItem(source.UserStatistics[i]);
            }
        }
        if (source.HostStatistics != null) {
            this.HostStatistics = new StatItem[source.HostStatistics.length];
            for (int i = 0; i < source.HostStatistics.length; i++) {
                this.HostStatistics[i] = new StatItem(source.HostStatistics[i]);
            }
        }
        if (source.DBStatistics != null) {
            this.DBStatistics = new StatItem[source.DBStatistics.length];
            for (int i = 0; i < source.DBStatistics.length; i++) {
                this.DBStatistics[i] = new StatItem(source.DBStatistics[i]);
            }
        }
        if (source.SqlTplStatistics != null) {
            this.SqlTplStatistics = new SqlTplStatItem[source.SqlTplStatistics.length];
            for (int i = 0; i < source.SqlTplStatistics.length; i++) {
                this.SqlTplStatistics[i] = new SqlTplStatItem(source.SqlTplStatistics[i]);
            }
        }
        if (source.NodeStatistics != null) {
            this.NodeStatistics = new NodeStatItem[source.NodeStatistics.length];
            for (int i = 0; i < source.NodeStatistics.length; i++) {
                this.NodeStatistics[i] = new NodeStatItem(source.NodeStatistics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "UserStatistics.", this.UserStatistics);
        this.setParamArrayObj(map, prefix + "HostStatistics.", this.HostStatistics);
        this.setParamArrayObj(map, prefix + "DBStatistics.", this.DBStatistics);
        this.setParamArrayObj(map, prefix + "SqlTplStatistics.", this.SqlTplStatistics);
        this.setParamArrayObj(map, prefix + "NodeStatistics.", this.NodeStatistics);

    }
}

