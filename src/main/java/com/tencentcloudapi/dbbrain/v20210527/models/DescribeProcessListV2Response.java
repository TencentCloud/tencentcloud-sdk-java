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

public class DescribeProcessListV2Response extends AbstractModel {

    /**
    * <p>MySQL系列产品（mysql/cynosdb/tdstore/dcdb/mariadb）的会话列表结果。当产品为 mysql/cynosdb/tdstore/dcdb/mariadb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MysqlResult")
    @Expose
    private MysqlProcessResult MysqlResult;

    /**
    * <p>MongoDB产品的会话列表结果。当产品为 mongodb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MongodbResult")
    @Expose
    private MongodbProcessResult MongodbResult;

    /**
    * <p>PostgreSQL产品的会话列表结果。当产品为 postgres 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PostgresResult")
    @Expose
    private PostgresProcessResult PostgresResult;

    /**
    * <p>Redis产品的会话列表结果。当产品为 redis 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RedisResult")
    @Expose
    private RedisProcessResult RedisResult;

    /**
    * <p>SQL Server产品的会话列表结果。当产品为 sqlserver 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlserverResult")
    @Expose
    private SqlServerProcessResult SqlserverResult;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>MySQL系列产品（mysql/cynosdb/tdstore/dcdb/mariadb）的会话列表结果。当产品为 mysql/cynosdb/tdstore/dcdb/mariadb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MysqlResult <p>MySQL系列产品（mysql/cynosdb/tdstore/dcdb/mariadb）的会话列表结果。当产品为 mysql/cynosdb/tdstore/dcdb/mariadb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MysqlProcessResult getMysqlResult() {
        return this.MysqlResult;
    }

    /**
     * Set <p>MySQL系列产品（mysql/cynosdb/tdstore/dcdb/mariadb）的会话列表结果。当产品为 mysql/cynosdb/tdstore/dcdb/mariadb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MysqlResult <p>MySQL系列产品（mysql/cynosdb/tdstore/dcdb/mariadb）的会话列表结果。当产品为 mysql/cynosdb/tdstore/dcdb/mariadb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMysqlResult(MysqlProcessResult MysqlResult) {
        this.MysqlResult = MysqlResult;
    }

    /**
     * Get <p>MongoDB产品的会话列表结果。当产品为 mongodb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MongodbResult <p>MongoDB产品的会话列表结果。当产品为 mongodb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MongodbProcessResult getMongodbResult() {
        return this.MongodbResult;
    }

    /**
     * Set <p>MongoDB产品的会话列表结果。当产品为 mongodb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MongodbResult <p>MongoDB产品的会话列表结果。当产品为 mongodb 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMongodbResult(MongodbProcessResult MongodbResult) {
        this.MongodbResult = MongodbResult;
    }

    /**
     * Get <p>PostgreSQL产品的会话列表结果。当产品为 postgres 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PostgresResult <p>PostgreSQL产品的会话列表结果。当产品为 postgres 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PostgresProcessResult getPostgresResult() {
        return this.PostgresResult;
    }

    /**
     * Set <p>PostgreSQL产品的会话列表结果。当产品为 postgres 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PostgresResult <p>PostgreSQL产品的会话列表结果。当产品为 postgres 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPostgresResult(PostgresProcessResult PostgresResult) {
        this.PostgresResult = PostgresResult;
    }

    /**
     * Get <p>Redis产品的会话列表结果。当产品为 redis 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RedisResult <p>Redis产品的会话列表结果。当产品为 redis 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public RedisProcessResult getRedisResult() {
        return this.RedisResult;
    }

    /**
     * Set <p>Redis产品的会话列表结果。当产品为 redis 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RedisResult <p>Redis产品的会话列表结果。当产品为 redis 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRedisResult(RedisProcessResult RedisResult) {
        this.RedisResult = RedisResult;
    }

    /**
     * Get <p>SQL Server产品的会话列表结果。当产品为 sqlserver 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlserverResult <p>SQL Server产品的会话列表结果。当产品为 sqlserver 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SqlServerProcessResult getSqlserverResult() {
        return this.SqlserverResult;
    }

    /**
     * Set <p>SQL Server产品的会话列表结果。当产品为 sqlserver 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlserverResult <p>SQL Server产品的会话列表结果。当产品为 sqlserver 时返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlserverResult(SqlServerProcessResult SqlserverResult) {
        this.SqlserverResult = SqlserverResult;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeProcessListV2Response() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListV2Response(DescribeProcessListV2Response source) {
        if (source.MysqlResult != null) {
            this.MysqlResult = new MysqlProcessResult(source.MysqlResult);
        }
        if (source.MongodbResult != null) {
            this.MongodbResult = new MongodbProcessResult(source.MongodbResult);
        }
        if (source.PostgresResult != null) {
            this.PostgresResult = new PostgresProcessResult(source.PostgresResult);
        }
        if (source.RedisResult != null) {
            this.RedisResult = new RedisProcessResult(source.RedisResult);
        }
        if (source.SqlserverResult != null) {
            this.SqlserverResult = new SqlServerProcessResult(source.SqlserverResult);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "MysqlResult.", this.MysqlResult);
        this.setParamObj(map, prefix + "MongodbResult.", this.MongodbResult);
        this.setParamObj(map, prefix + "PostgresResult.", this.PostgresResult);
        this.setParamObj(map, prefix + "RedisResult.", this.RedisResult);
        this.setParamObj(map, prefix + "SqlserverResult.", this.SqlserverResult);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

