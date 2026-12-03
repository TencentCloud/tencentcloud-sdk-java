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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RollBackClusterRequest extends AbstractModel {

    /**
    * <p>集群ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>回档策略 timeRollback-按时间点回档 snapRollback-按备份文件回档</p>
    */
    @SerializedName("RollbackStrategy")
    @Expose
    private String RollbackStrategy;

    /**
    * <p>备份文件ID。<br>回档策略为按备份文件回档时必填。</p>
    */
    @SerializedName("RollbackId")
    @Expose
    private Long RollbackId;

    /**
    * <p>期望回档时间。<br>回档策略为timeRollback按时间点回档时必填。</p>
    */
    @SerializedName("ExpectTime")
    @Expose
    private String ExpectTime;

    /**
    * <p>期望阈值（已废弃）</p>
    */
    @SerializedName("ExpectTimeThresh")
    @Expose
    private Long ExpectTimeThresh;

    /**
    * <p>回档数据库列表</p>
    */
    @SerializedName("RollbackDatabases")
    @Expose
    private RollbackDatabase [] RollbackDatabases;

    /**
    * <p>回档数据库表列表</p>
    */
    @SerializedName("RollbackTables")
    @Expose
    private RollbackTable [] RollbackTables;

    /**
    * <p>按时间点回档模式，full: 普通; db: 快速; table: 极速  （默认是普通）</p>
    */
    @SerializedName("RollbackMode")
    @Expose
    private String RollbackMode;

    /**
    * <p>保险箱id</p>
    */
    @SerializedName("VaultId")
    @Expose
    private String VaultId;

    /**
     * Get <p>集群ID</p> 
     * @return ClusterId <p>集群ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群ID</p>
     * @param ClusterId <p>集群ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>回档策略 timeRollback-按时间点回档 snapRollback-按备份文件回档</p> 
     * @return RollbackStrategy <p>回档策略 timeRollback-按时间点回档 snapRollback-按备份文件回档</p>
     */
    public String getRollbackStrategy() {
        return this.RollbackStrategy;
    }

    /**
     * Set <p>回档策略 timeRollback-按时间点回档 snapRollback-按备份文件回档</p>
     * @param RollbackStrategy <p>回档策略 timeRollback-按时间点回档 snapRollback-按备份文件回档</p>
     */
    public void setRollbackStrategy(String RollbackStrategy) {
        this.RollbackStrategy = RollbackStrategy;
    }

    /**
     * Get <p>备份文件ID。<br>回档策略为按备份文件回档时必填。</p> 
     * @return RollbackId <p>备份文件ID。<br>回档策略为按备份文件回档时必填。</p>
     */
    public Long getRollbackId() {
        return this.RollbackId;
    }

    /**
     * Set <p>备份文件ID。<br>回档策略为按备份文件回档时必填。</p>
     * @param RollbackId <p>备份文件ID。<br>回档策略为按备份文件回档时必填。</p>
     */
    public void setRollbackId(Long RollbackId) {
        this.RollbackId = RollbackId;
    }

    /**
     * Get <p>期望回档时间。<br>回档策略为timeRollback按时间点回档时必填。</p> 
     * @return ExpectTime <p>期望回档时间。<br>回档策略为timeRollback按时间点回档时必填。</p>
     */
    public String getExpectTime() {
        return this.ExpectTime;
    }

    /**
     * Set <p>期望回档时间。<br>回档策略为timeRollback按时间点回档时必填。</p>
     * @param ExpectTime <p>期望回档时间。<br>回档策略为timeRollback按时间点回档时必填。</p>
     */
    public void setExpectTime(String ExpectTime) {
        this.ExpectTime = ExpectTime;
    }

    /**
     * Get <p>期望阈值（已废弃）</p> 
     * @return ExpectTimeThresh <p>期望阈值（已废弃）</p>
     */
    public Long getExpectTimeThresh() {
        return this.ExpectTimeThresh;
    }

    /**
     * Set <p>期望阈值（已废弃）</p>
     * @param ExpectTimeThresh <p>期望阈值（已废弃）</p>
     */
    public void setExpectTimeThresh(Long ExpectTimeThresh) {
        this.ExpectTimeThresh = ExpectTimeThresh;
    }

    /**
     * Get <p>回档数据库列表</p> 
     * @return RollbackDatabases <p>回档数据库列表</p>
     */
    public RollbackDatabase [] getRollbackDatabases() {
        return this.RollbackDatabases;
    }

    /**
     * Set <p>回档数据库列表</p>
     * @param RollbackDatabases <p>回档数据库列表</p>
     */
    public void setRollbackDatabases(RollbackDatabase [] RollbackDatabases) {
        this.RollbackDatabases = RollbackDatabases;
    }

    /**
     * Get <p>回档数据库表列表</p> 
     * @return RollbackTables <p>回档数据库表列表</p>
     */
    public RollbackTable [] getRollbackTables() {
        return this.RollbackTables;
    }

    /**
     * Set <p>回档数据库表列表</p>
     * @param RollbackTables <p>回档数据库表列表</p>
     */
    public void setRollbackTables(RollbackTable [] RollbackTables) {
        this.RollbackTables = RollbackTables;
    }

    /**
     * Get <p>按时间点回档模式，full: 普通; db: 快速; table: 极速  （默认是普通）</p> 
     * @return RollbackMode <p>按时间点回档模式，full: 普通; db: 快速; table: 极速  （默认是普通）</p>
     */
    public String getRollbackMode() {
        return this.RollbackMode;
    }

    /**
     * Set <p>按时间点回档模式，full: 普通; db: 快速; table: 极速  （默认是普通）</p>
     * @param RollbackMode <p>按时间点回档模式，full: 普通; db: 快速; table: 极速  （默认是普通）</p>
     */
    public void setRollbackMode(String RollbackMode) {
        this.RollbackMode = RollbackMode;
    }

    /**
     * Get <p>保险箱id</p> 
     * @return VaultId <p>保险箱id</p>
     */
    public String getVaultId() {
        return this.VaultId;
    }

    /**
     * Set <p>保险箱id</p>
     * @param VaultId <p>保险箱id</p>
     */
    public void setVaultId(String VaultId) {
        this.VaultId = VaultId;
    }

    public RollBackClusterRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RollBackClusterRequest(RollBackClusterRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.RollbackStrategy != null) {
            this.RollbackStrategy = new String(source.RollbackStrategy);
        }
        if (source.RollbackId != null) {
            this.RollbackId = new Long(source.RollbackId);
        }
        if (source.ExpectTime != null) {
            this.ExpectTime = new String(source.ExpectTime);
        }
        if (source.ExpectTimeThresh != null) {
            this.ExpectTimeThresh = new Long(source.ExpectTimeThresh);
        }
        if (source.RollbackDatabases != null) {
            this.RollbackDatabases = new RollbackDatabase[source.RollbackDatabases.length];
            for (int i = 0; i < source.RollbackDatabases.length; i++) {
                this.RollbackDatabases[i] = new RollbackDatabase(source.RollbackDatabases[i]);
            }
        }
        if (source.RollbackTables != null) {
            this.RollbackTables = new RollbackTable[source.RollbackTables.length];
            for (int i = 0; i < source.RollbackTables.length; i++) {
                this.RollbackTables[i] = new RollbackTable(source.RollbackTables[i]);
            }
        }
        if (source.RollbackMode != null) {
            this.RollbackMode = new String(source.RollbackMode);
        }
        if (source.VaultId != null) {
            this.VaultId = new String(source.VaultId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "RollbackStrategy", this.RollbackStrategy);
        this.setParamSimple(map, prefix + "RollbackId", this.RollbackId);
        this.setParamSimple(map, prefix + "ExpectTime", this.ExpectTime);
        this.setParamSimple(map, prefix + "ExpectTimeThresh", this.ExpectTimeThresh);
        this.setParamArrayObj(map, prefix + "RollbackDatabases.", this.RollbackDatabases);
        this.setParamArrayObj(map, prefix + "RollbackTables.", this.RollbackTables);
        this.setParamSimple(map, prefix + "RollbackMode", this.RollbackMode);
        this.setParamSimple(map, prefix + "VaultId", this.VaultId);

    }
}

