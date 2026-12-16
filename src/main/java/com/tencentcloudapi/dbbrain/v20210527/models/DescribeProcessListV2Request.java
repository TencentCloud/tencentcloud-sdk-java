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

public class DescribeProcessListV2Request extends AbstractModel {

    /**
    * <p>服务产品类型，支持值包括：mysql（云数据库 MySQL）、cynosdb（云原生数据库 CynosDB）、tdstore（TDSQL TDStore）、postgres（云数据库 PostgreSQL）、mongodb（云数据库 MongoDB）、redis（云数据库 Redis）。</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>实例ID。</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>实例节点ID。</p>
    */
    @SerializedName("InstanceNodeId")
    @Expose
    private String InstanceNodeId;

    /**
    * <p>节点ID列表。</p>
    */
    @SerializedName("NodeIds")
    @Expose
    private String [] NodeIds;

    /**
    * <p>查询数目，默认为20。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>是否返回统计信息。</p>
    */
    @SerializedName("Statistics")
    @Expose
    private Boolean Statistics;

    /**
    * <p>MySQL系列产品(mysql, cynosdb, dcdb, mariadb, tdstore, dbbrain-mysql)特有参数。</p>
    */
    @SerializedName("Mysql")
    @Expose
    private DescribeProcessListMysqlParams Mysql;

    /**
    * <p>MongoDB特有参数。</p>
    */
    @SerializedName("Mongodb")
    @Expose
    private DescribeProcessListMongodbParams Mongodb;

    /**
    * <p>PostgreSQL特有参数。</p>
    */
    @SerializedName("Postgres")
    @Expose
    private DescribeProcessListPostgresParams Postgres;

    /**
    * <p>Redis特有参数。</p>
    */
    @SerializedName("Redis")
    @Expose
    private DescribeProcessListRedisParams Redis;

    /**
    * <p>SQL Server特有参数。</p>
    */
    @SerializedName("Sqlserver")
    @Expose
    private DescribeProcessListSqlServerParams Sqlserver;

    /**
     * Get <p>服务产品类型，支持值包括：mysql（云数据库 MySQL）、cynosdb（云原生数据库 CynosDB）、tdstore（TDSQL TDStore）、postgres（云数据库 PostgreSQL）、mongodb（云数据库 MongoDB）、redis（云数据库 Redis）。</p> 
     * @return Product <p>服务产品类型，支持值包括：mysql（云数据库 MySQL）、cynosdb（云原生数据库 CynosDB）、tdstore（TDSQL TDStore）、postgres（云数据库 PostgreSQL）、mongodb（云数据库 MongoDB）、redis（云数据库 Redis）。</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>服务产品类型，支持值包括：mysql（云数据库 MySQL）、cynosdb（云原生数据库 CynosDB）、tdstore（TDSQL TDStore）、postgres（云数据库 PostgreSQL）、mongodb（云数据库 MongoDB）、redis（云数据库 Redis）。</p>
     * @param Product <p>服务产品类型，支持值包括：mysql（云数据库 MySQL）、cynosdb（云原生数据库 CynosDB）、tdstore（TDSQL TDStore）、postgres（云数据库 PostgreSQL）、mongodb（云数据库 MongoDB）、redis（云数据库 Redis）。</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>实例ID。</p> 
     * @return InstanceId <p>实例ID。</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID。</p>
     * @param InstanceId <p>实例ID。</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>实例节点ID。</p> 
     * @return InstanceNodeId <p>实例节点ID。</p>
     */
    public String getInstanceNodeId() {
        return this.InstanceNodeId;
    }

    /**
     * Set <p>实例节点ID。</p>
     * @param InstanceNodeId <p>实例节点ID。</p>
     */
    public void setInstanceNodeId(String InstanceNodeId) {
        this.InstanceNodeId = InstanceNodeId;
    }

    /**
     * Get <p>节点ID列表。</p> 
     * @return NodeIds <p>节点ID列表。</p>
     */
    public String [] getNodeIds() {
        return this.NodeIds;
    }

    /**
     * Set <p>节点ID列表。</p>
     * @param NodeIds <p>节点ID列表。</p>
     */
    public void setNodeIds(String [] NodeIds) {
        this.NodeIds = NodeIds;
    }

    /**
     * Get <p>查询数目，默认为20。</p> 
     * @return Limit <p>查询数目，默认为20。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>查询数目，默认为20。</p>
     * @param Limit <p>查询数目，默认为20。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>是否返回统计信息。</p> 
     * @return Statistics <p>是否返回统计信息。</p>
     */
    public Boolean getStatistics() {
        return this.Statistics;
    }

    /**
     * Set <p>是否返回统计信息。</p>
     * @param Statistics <p>是否返回统计信息。</p>
     */
    public void setStatistics(Boolean Statistics) {
        this.Statistics = Statistics;
    }

    /**
     * Get <p>MySQL系列产品(mysql, cynosdb, dcdb, mariadb, tdstore, dbbrain-mysql)特有参数。</p> 
     * @return Mysql <p>MySQL系列产品(mysql, cynosdb, dcdb, mariadb, tdstore, dbbrain-mysql)特有参数。</p>
     */
    public DescribeProcessListMysqlParams getMysql() {
        return this.Mysql;
    }

    /**
     * Set <p>MySQL系列产品(mysql, cynosdb, dcdb, mariadb, tdstore, dbbrain-mysql)特有参数。</p>
     * @param Mysql <p>MySQL系列产品(mysql, cynosdb, dcdb, mariadb, tdstore, dbbrain-mysql)特有参数。</p>
     */
    public void setMysql(DescribeProcessListMysqlParams Mysql) {
        this.Mysql = Mysql;
    }

    /**
     * Get <p>MongoDB特有参数。</p> 
     * @return Mongodb <p>MongoDB特有参数。</p>
     */
    public DescribeProcessListMongodbParams getMongodb() {
        return this.Mongodb;
    }

    /**
     * Set <p>MongoDB特有参数。</p>
     * @param Mongodb <p>MongoDB特有参数。</p>
     */
    public void setMongodb(DescribeProcessListMongodbParams Mongodb) {
        this.Mongodb = Mongodb;
    }

    /**
     * Get <p>PostgreSQL特有参数。</p> 
     * @return Postgres <p>PostgreSQL特有参数。</p>
     */
    public DescribeProcessListPostgresParams getPostgres() {
        return this.Postgres;
    }

    /**
     * Set <p>PostgreSQL特有参数。</p>
     * @param Postgres <p>PostgreSQL特有参数。</p>
     */
    public void setPostgres(DescribeProcessListPostgresParams Postgres) {
        this.Postgres = Postgres;
    }

    /**
     * Get <p>Redis特有参数。</p> 
     * @return Redis <p>Redis特有参数。</p>
     */
    public DescribeProcessListRedisParams getRedis() {
        return this.Redis;
    }

    /**
     * Set <p>Redis特有参数。</p>
     * @param Redis <p>Redis特有参数。</p>
     */
    public void setRedis(DescribeProcessListRedisParams Redis) {
        this.Redis = Redis;
    }

    /**
     * Get <p>SQL Server特有参数。</p> 
     * @return Sqlserver <p>SQL Server特有参数。</p>
     */
    public DescribeProcessListSqlServerParams getSqlserver() {
        return this.Sqlserver;
    }

    /**
     * Set <p>SQL Server特有参数。</p>
     * @param Sqlserver <p>SQL Server特有参数。</p>
     */
    public void setSqlserver(DescribeProcessListSqlServerParams Sqlserver) {
        this.Sqlserver = Sqlserver;
    }

    public DescribeProcessListV2Request() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListV2Request(DescribeProcessListV2Request source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceNodeId != null) {
            this.InstanceNodeId = new String(source.InstanceNodeId);
        }
        if (source.NodeIds != null) {
            this.NodeIds = new String[source.NodeIds.length];
            for (int i = 0; i < source.NodeIds.length; i++) {
                this.NodeIds[i] = new String(source.NodeIds[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Statistics != null) {
            this.Statistics = new Boolean(source.Statistics);
        }
        if (source.Mysql != null) {
            this.Mysql = new DescribeProcessListMysqlParams(source.Mysql);
        }
        if (source.Mongodb != null) {
            this.Mongodb = new DescribeProcessListMongodbParams(source.Mongodb);
        }
        if (source.Postgres != null) {
            this.Postgres = new DescribeProcessListPostgresParams(source.Postgres);
        }
        if (source.Redis != null) {
            this.Redis = new DescribeProcessListRedisParams(source.Redis);
        }
        if (source.Sqlserver != null) {
            this.Sqlserver = new DescribeProcessListSqlServerParams(source.Sqlserver);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceNodeId", this.InstanceNodeId);
        this.setParamArraySimple(map, prefix + "NodeIds.", this.NodeIds);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Statistics", this.Statistics);
        this.setParamObj(map, prefix + "Mysql.", this.Mysql);
        this.setParamObj(map, prefix + "Mongodb.", this.Mongodb);
        this.setParamObj(map, prefix + "Postgres.", this.Postgres);
        this.setParamObj(map, prefix + "Redis.", this.Redis);
        this.setParamObj(map, prefix + "Sqlserver.", this.Sqlserver);

    }
}

