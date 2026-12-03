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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeTableMetasWithoutColumnRequest extends AbstractModel {

    /**
    * <p>分页页码</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>分页大小</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>过滤字段:dbName-数据库名称bizCatalogIds-资产目录IDDataLayerUuid-数仓分层IDownerAccount-负责人IDassetStatus-资产状态：1-已上架 0-未上架assetLevel-资产等级：40-核心30-重要 20-一般 10-临时 msTypes-数据源类型：例如TENCENT_MYSQL-腾讯云MySQL，数据源类型ID可参考[  {    &quot;DisplayName&quot;: &quot;TCHouse-P&quot;,    &quot;Id&quot;: &quot;TCHOUSE_P&quot;  },  {    &quot;DisplayName&quot;: &quot;Iceberg&quot;,    &quot;Id&quot;: &quot;ICEBERG&quot;  },  {    &quot;DisplayName&quot;: &quot;Hive&quot;,    &quot;Id&quot;: &quot;HIVE&quot;  },  {    &quot;DisplayName&quot;: &quot;HBase&quot;,    &quot;Id&quot;: &quot;HBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;DLC&quot;,    &quot;Id&quot;: &quot;DLC&quot;  },  {    &quot;DisplayName&quot;: &quot;腾讯云MySQL&quot;,    &quot;Id&quot;: &quot;TENCENT_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-D&quot;,    &quot;Id&quot;: &quot;TCHOUSE_D&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-C&quot;,    &quot;Id&quot;: &quot;TCHOUSE_C&quot;  },  {    &quot;DisplayName&quot;: &quot;EMR StarRocks&quot;,    &quot;Id&quot;: &quot;EMR_STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;Doris&quot;,    &quot;Id&quot;: &quot;DORIS&quot;  },  {    &quot;DisplayName&quot;: &quot;MySQL&quot;,    &quot;Id&quot;: &quot;MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;Oracle&quot;,    &quot;Id&quot;: &quot;ORACLE&quot;  },  {    &quot;DisplayName&quot;: &quot;PostgreSQL&quot;,    &quot;Id&quot;: &quot;POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;SQL Server&quot;,    &quot;Id&quot;: &quot;SQLSERVER&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL PostgreSQL&quot;,    &quot;Id&quot;: &quot;TDSQL_POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;Greenplum&quot;,    &quot;Id&quot;: &quot;GREENPLUM&quot;  },  {    &quot;DisplayName&quot;: &quot;StarRocks&quot;,    &quot;Id&quot;: &quot;STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;ClickHouse&quot;,    &quot;Id&quot;: &quot;CLICKHOUSE&quot;  },  {    &quot;DisplayName&quot;: &quot;INFLUXDB&quot;,    &quot;Id&quot;: &quot;INFLUXDB&quot;  },  {    &quot;DisplayName&quot;: &quot;达梦DM&quot;,    &quot;Id&quot;: &quot;DM&quot;  },  {    &quot;DisplayName&quot;: &quot;OceanBase&quot;,    &quot;Id&quot;: &quot;OCEANBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL MySQL&quot;,    &quot;Id&quot;: &quot;TDSQL_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;GaussDB&quot;,    &quot;Id&quot;: &quot;GAUSSDB&quot;  }]projectIds-归属项目IDkeyword-关键字，支持表名/表中文名/数据库名</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>排序字段</p>
    */
    @SerializedName("OrderFields")
    @Expose
    private OrderField [] OrderFields;

    /**
     * Get <p>分页页码</p> 
     * @return PageNumber <p>分页页码</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>分页页码</p>
     * @param PageNumber <p>分页页码</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>分页大小</p> 
     * @return PageSize <p>分页大小</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>分页大小</p>
     * @param PageSize <p>分页大小</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>过滤字段:dbName-数据库名称bizCatalogIds-资产目录IDDataLayerUuid-数仓分层IDownerAccount-负责人IDassetStatus-资产状态：1-已上架 0-未上架assetLevel-资产等级：40-核心30-重要 20-一般 10-临时 msTypes-数据源类型：例如TENCENT_MYSQL-腾讯云MySQL，数据源类型ID可参考[  {    &quot;DisplayName&quot;: &quot;TCHouse-P&quot;,    &quot;Id&quot;: &quot;TCHOUSE_P&quot;  },  {    &quot;DisplayName&quot;: &quot;Iceberg&quot;,    &quot;Id&quot;: &quot;ICEBERG&quot;  },  {    &quot;DisplayName&quot;: &quot;Hive&quot;,    &quot;Id&quot;: &quot;HIVE&quot;  },  {    &quot;DisplayName&quot;: &quot;HBase&quot;,    &quot;Id&quot;: &quot;HBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;DLC&quot;,    &quot;Id&quot;: &quot;DLC&quot;  },  {    &quot;DisplayName&quot;: &quot;腾讯云MySQL&quot;,    &quot;Id&quot;: &quot;TENCENT_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-D&quot;,    &quot;Id&quot;: &quot;TCHOUSE_D&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-C&quot;,    &quot;Id&quot;: &quot;TCHOUSE_C&quot;  },  {    &quot;DisplayName&quot;: &quot;EMR StarRocks&quot;,    &quot;Id&quot;: &quot;EMR_STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;Doris&quot;,    &quot;Id&quot;: &quot;DORIS&quot;  },  {    &quot;DisplayName&quot;: &quot;MySQL&quot;,    &quot;Id&quot;: &quot;MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;Oracle&quot;,    &quot;Id&quot;: &quot;ORACLE&quot;  },  {    &quot;DisplayName&quot;: &quot;PostgreSQL&quot;,    &quot;Id&quot;: &quot;POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;SQL Server&quot;,    &quot;Id&quot;: &quot;SQLSERVER&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL PostgreSQL&quot;,    &quot;Id&quot;: &quot;TDSQL_POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;Greenplum&quot;,    &quot;Id&quot;: &quot;GREENPLUM&quot;  },  {    &quot;DisplayName&quot;: &quot;StarRocks&quot;,    &quot;Id&quot;: &quot;STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;ClickHouse&quot;,    &quot;Id&quot;: &quot;CLICKHOUSE&quot;  },  {    &quot;DisplayName&quot;: &quot;INFLUXDB&quot;,    &quot;Id&quot;: &quot;INFLUXDB&quot;  },  {    &quot;DisplayName&quot;: &quot;达梦DM&quot;,    &quot;Id&quot;: &quot;DM&quot;  },  {    &quot;DisplayName&quot;: &quot;OceanBase&quot;,    &quot;Id&quot;: &quot;OCEANBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL MySQL&quot;,    &quot;Id&quot;: &quot;TDSQL_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;GaussDB&quot;,    &quot;Id&quot;: &quot;GAUSSDB&quot;  }]projectIds-归属项目IDkeyword-关键字，支持表名/表中文名/数据库名</p> 
     * @return Filters <p>过滤字段:dbName-数据库名称bizCatalogIds-资产目录IDDataLayerUuid-数仓分层IDownerAccount-负责人IDassetStatus-资产状态：1-已上架 0-未上架assetLevel-资产等级：40-核心30-重要 20-一般 10-临时 msTypes-数据源类型：例如TENCENT_MYSQL-腾讯云MySQL，数据源类型ID可参考[  {    &quot;DisplayName&quot;: &quot;TCHouse-P&quot;,    &quot;Id&quot;: &quot;TCHOUSE_P&quot;  },  {    &quot;DisplayName&quot;: &quot;Iceberg&quot;,    &quot;Id&quot;: &quot;ICEBERG&quot;  },  {    &quot;DisplayName&quot;: &quot;Hive&quot;,    &quot;Id&quot;: &quot;HIVE&quot;  },  {    &quot;DisplayName&quot;: &quot;HBase&quot;,    &quot;Id&quot;: &quot;HBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;DLC&quot;,    &quot;Id&quot;: &quot;DLC&quot;  },  {    &quot;DisplayName&quot;: &quot;腾讯云MySQL&quot;,    &quot;Id&quot;: &quot;TENCENT_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-D&quot;,    &quot;Id&quot;: &quot;TCHOUSE_D&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-C&quot;,    &quot;Id&quot;: &quot;TCHOUSE_C&quot;  },  {    &quot;DisplayName&quot;: &quot;EMR StarRocks&quot;,    &quot;Id&quot;: &quot;EMR_STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;Doris&quot;,    &quot;Id&quot;: &quot;DORIS&quot;  },  {    &quot;DisplayName&quot;: &quot;MySQL&quot;,    &quot;Id&quot;: &quot;MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;Oracle&quot;,    &quot;Id&quot;: &quot;ORACLE&quot;  },  {    &quot;DisplayName&quot;: &quot;PostgreSQL&quot;,    &quot;Id&quot;: &quot;POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;SQL Server&quot;,    &quot;Id&quot;: &quot;SQLSERVER&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL PostgreSQL&quot;,    &quot;Id&quot;: &quot;TDSQL_POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;Greenplum&quot;,    &quot;Id&quot;: &quot;GREENPLUM&quot;  },  {    &quot;DisplayName&quot;: &quot;StarRocks&quot;,    &quot;Id&quot;: &quot;STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;ClickHouse&quot;,    &quot;Id&quot;: &quot;CLICKHOUSE&quot;  },  {    &quot;DisplayName&quot;: &quot;INFLUXDB&quot;,    &quot;Id&quot;: &quot;INFLUXDB&quot;  },  {    &quot;DisplayName&quot;: &quot;达梦DM&quot;,    &quot;Id&quot;: &quot;DM&quot;  },  {    &quot;DisplayName&quot;: &quot;OceanBase&quot;,    &quot;Id&quot;: &quot;OCEANBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL MySQL&quot;,    &quot;Id&quot;: &quot;TDSQL_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;GaussDB&quot;,    &quot;Id&quot;: &quot;GAUSSDB&quot;  }]projectIds-归属项目IDkeyword-关键字，支持表名/表中文名/数据库名</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤字段:dbName-数据库名称bizCatalogIds-资产目录IDDataLayerUuid-数仓分层IDownerAccount-负责人IDassetStatus-资产状态：1-已上架 0-未上架assetLevel-资产等级：40-核心30-重要 20-一般 10-临时 msTypes-数据源类型：例如TENCENT_MYSQL-腾讯云MySQL，数据源类型ID可参考[  {    &quot;DisplayName&quot;: &quot;TCHouse-P&quot;,    &quot;Id&quot;: &quot;TCHOUSE_P&quot;  },  {    &quot;DisplayName&quot;: &quot;Iceberg&quot;,    &quot;Id&quot;: &quot;ICEBERG&quot;  },  {    &quot;DisplayName&quot;: &quot;Hive&quot;,    &quot;Id&quot;: &quot;HIVE&quot;  },  {    &quot;DisplayName&quot;: &quot;HBase&quot;,    &quot;Id&quot;: &quot;HBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;DLC&quot;,    &quot;Id&quot;: &quot;DLC&quot;  },  {    &quot;DisplayName&quot;: &quot;腾讯云MySQL&quot;,    &quot;Id&quot;: &quot;TENCENT_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-D&quot;,    &quot;Id&quot;: &quot;TCHOUSE_D&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-C&quot;,    &quot;Id&quot;: &quot;TCHOUSE_C&quot;  },  {    &quot;DisplayName&quot;: &quot;EMR StarRocks&quot;,    &quot;Id&quot;: &quot;EMR_STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;Doris&quot;,    &quot;Id&quot;: &quot;DORIS&quot;  },  {    &quot;DisplayName&quot;: &quot;MySQL&quot;,    &quot;Id&quot;: &quot;MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;Oracle&quot;,    &quot;Id&quot;: &quot;ORACLE&quot;  },  {    &quot;DisplayName&quot;: &quot;PostgreSQL&quot;,    &quot;Id&quot;: &quot;POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;SQL Server&quot;,    &quot;Id&quot;: &quot;SQLSERVER&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL PostgreSQL&quot;,    &quot;Id&quot;: &quot;TDSQL_POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;Greenplum&quot;,    &quot;Id&quot;: &quot;GREENPLUM&quot;  },  {    &quot;DisplayName&quot;: &quot;StarRocks&quot;,    &quot;Id&quot;: &quot;STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;ClickHouse&quot;,    &quot;Id&quot;: &quot;CLICKHOUSE&quot;  },  {    &quot;DisplayName&quot;: &quot;INFLUXDB&quot;,    &quot;Id&quot;: &quot;INFLUXDB&quot;  },  {    &quot;DisplayName&quot;: &quot;达梦DM&quot;,    &quot;Id&quot;: &quot;DM&quot;  },  {    &quot;DisplayName&quot;: &quot;OceanBase&quot;,    &quot;Id&quot;: &quot;OCEANBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL MySQL&quot;,    &quot;Id&quot;: &quot;TDSQL_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;GaussDB&quot;,    &quot;Id&quot;: &quot;GAUSSDB&quot;  }]projectIds-归属项目IDkeyword-关键字，支持表名/表中文名/数据库名</p>
     * @param Filters <p>过滤字段:dbName-数据库名称bizCatalogIds-资产目录IDDataLayerUuid-数仓分层IDownerAccount-负责人IDassetStatus-资产状态：1-已上架 0-未上架assetLevel-资产等级：40-核心30-重要 20-一般 10-临时 msTypes-数据源类型：例如TENCENT_MYSQL-腾讯云MySQL，数据源类型ID可参考[  {    &quot;DisplayName&quot;: &quot;TCHouse-P&quot;,    &quot;Id&quot;: &quot;TCHOUSE_P&quot;  },  {    &quot;DisplayName&quot;: &quot;Iceberg&quot;,    &quot;Id&quot;: &quot;ICEBERG&quot;  },  {    &quot;DisplayName&quot;: &quot;Hive&quot;,    &quot;Id&quot;: &quot;HIVE&quot;  },  {    &quot;DisplayName&quot;: &quot;HBase&quot;,    &quot;Id&quot;: &quot;HBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;DLC&quot;,    &quot;Id&quot;: &quot;DLC&quot;  },  {    &quot;DisplayName&quot;: &quot;腾讯云MySQL&quot;,    &quot;Id&quot;: &quot;TENCENT_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-D&quot;,    &quot;Id&quot;: &quot;TCHOUSE_D&quot;  },  {    &quot;DisplayName&quot;: &quot;TCHouse-C&quot;,    &quot;Id&quot;: &quot;TCHOUSE_C&quot;  },  {    &quot;DisplayName&quot;: &quot;EMR StarRocks&quot;,    &quot;Id&quot;: &quot;EMR_STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;Doris&quot;,    &quot;Id&quot;: &quot;DORIS&quot;  },  {    &quot;DisplayName&quot;: &quot;MySQL&quot;,    &quot;Id&quot;: &quot;MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;Oracle&quot;,    &quot;Id&quot;: &quot;ORACLE&quot;  },  {    &quot;DisplayName&quot;: &quot;PostgreSQL&quot;,    &quot;Id&quot;: &quot;POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;SQL Server&quot;,    &quot;Id&quot;: &quot;SQLSERVER&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL PostgreSQL&quot;,    &quot;Id&quot;: &quot;TDSQL_POSTGRE&quot;  },  {    &quot;DisplayName&quot;: &quot;Greenplum&quot;,    &quot;Id&quot;: &quot;GREENPLUM&quot;  },  {    &quot;DisplayName&quot;: &quot;StarRocks&quot;,    &quot;Id&quot;: &quot;STARROCKS&quot;  },  {    &quot;DisplayName&quot;: &quot;ClickHouse&quot;,    &quot;Id&quot;: &quot;CLICKHOUSE&quot;  },  {    &quot;DisplayName&quot;: &quot;INFLUXDB&quot;,    &quot;Id&quot;: &quot;INFLUXDB&quot;  },  {    &quot;DisplayName&quot;: &quot;达梦DM&quot;,    &quot;Id&quot;: &quot;DM&quot;  },  {    &quot;DisplayName&quot;: &quot;OceanBase&quot;,    &quot;Id&quot;: &quot;OCEANBASE&quot;  },  {    &quot;DisplayName&quot;: &quot;TDSQL MySQL&quot;,    &quot;Id&quot;: &quot;TDSQL_MYSQL&quot;  },  {    &quot;DisplayName&quot;: &quot;GaussDB&quot;,    &quot;Id&quot;: &quot;GAUSSDB&quot;  }]projectIds-归属项目IDkeyword-关键字，支持表名/表中文名/数据库名</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>排序字段</p> 
     * @return OrderFields <p>排序字段</p>
     */
    public OrderField [] getOrderFields() {
        return this.OrderFields;
    }

    /**
     * Set <p>排序字段</p>
     * @param OrderFields <p>排序字段</p>
     */
    public void setOrderFields(OrderField [] OrderFields) {
        this.OrderFields = OrderFields;
    }

    public DescribeTableMetasWithoutColumnRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeTableMetasWithoutColumnRequest(DescribeTableMetasWithoutColumnRequest source) {
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.OrderFields != null) {
            this.OrderFields = new OrderField[source.OrderFields.length];
            for (int i = 0; i < source.OrderFields.length; i++) {
                this.OrderFields[i] = new OrderField(source.OrderFields[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamArrayObj(map, prefix + "OrderFields.", this.OrderFields);

    }
}

